package com.zq.food.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zq.food.common.exception.BusinessException;
import com.zq.food.common.result.ResultCode;
import com.zq.food.dao.mapper.SupplyChainRecordMapper;
import com.zq.food.entity.Enterprise;
import com.zq.food.entity.ProductionBatch;
import com.zq.food.entity.SupplyChainRecord;
import com.zq.food.entity.dto.ShipmentCreateDTO;
import com.zq.food.entity.enums.SupplyChainStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SupplyChainService extends ServiceImpl<SupplyChainRecordMapper, SupplyChainRecord> {

    private final EnterpriseService enterpriseService;
    private final ProductionBatchService productionBatchService;

    @Transactional(rollbackFor = Exception.class)
    public SupplyChainRecord createShipment(ShipmentCreateDTO dto) {
        Enterprise fromEnterprise = enterpriseService.getApprovedEnterprise(dto.getFromEnterpriseId());
        Enterprise toEnterprise = enterpriseService.getApprovedEnterprise(dto.getToEnterpriseId());

        ProductionBatch batch = productionBatchService.getById(dto.getBatchId());
        if (batch == null) {
            throw new BusinessException(ResultCode.BATCH_NOT_EXIST);
        }

        productionBatchService.checkBatchQualityForSupplyChain(batch);

        SupplyChainRecord record = new SupplyChainRecord();
        BeanUtils.copyProperties(dto, record);
        record.setStatus(SupplyChainStatus.IN_TRANSIT);

        this.save(record);
        log.info("发货记录创建成功: 批次ID={}, 从={}({}) -> 到={}({})", 
                dto.getBatchId(), 
                fromEnterprise.getName(), fromEnterprise.getId(),
                toEnterprise.getName(), toEnterprise.getId());
        return record;
    }

    @Transactional(rollbackFor = Exception.class)
    public SupplyChainRecord receive(Long id) {
        SupplyChainRecord record = this.getById(id);
        if (record == null) {
            throw new BusinessException(ResultCode.SUPPLY_CHAIN_NOT_EXIST);
        }
        if (!SupplyChainStatus.IN_TRANSIT.equals(record.getStatus())) {
            throw new BusinessException(ResultCode.SUPPLY_CHAIN_STATUS_ERROR);
        }

        record.setStatus(SupplyChainStatus.RECEIVED);
        record.setReceivedAt(LocalDateTime.now());
        this.updateById(record);

        log.info("收货确认: 记录ID={}", id);
        return record;
    }

    @Transactional(rollbackFor = Exception.class)
    public SupplyChainRecord reject(Long id, String reason) {
        SupplyChainRecord record = this.getById(id);
        if (record == null) {
            throw new BusinessException(ResultCode.SUPPLY_CHAIN_NOT_EXIST);
        }
        if (!SupplyChainStatus.IN_TRANSIT.equals(record.getStatus())) {
            throw new BusinessException(ResultCode.SUPPLY_CHAIN_STATUS_ERROR);
        }

        record.setStatus(SupplyChainStatus.REJECTED);
        record.setReceivedAt(LocalDateTime.now());
        this.updateById(record);

        log.info("拒收: 记录ID={}, 原因={}", id, reason);
        return record;
    }

    public List<SupplyChainRecord> findByTraceCode(String traceCode) {
        return baseMapper.findByTraceCode(traceCode);
    }

    public List<SupplyChainRecord> findByBatchId(Long batchId) {
        return baseMapper.findByBatchId(batchId);
    }
}
