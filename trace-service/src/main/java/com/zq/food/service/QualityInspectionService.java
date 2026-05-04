package com.zq.food.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zq.food.common.exception.BusinessException;
import com.zq.food.common.result.ResultCode;
import com.zq.food.dao.mapper.QualityInspectionMapper;
import com.zq.food.entity.ProductionBatch;
import com.zq.food.entity.QualityInspection;
import com.zq.food.entity.dto.InspectionCreateDTO;
import com.zq.food.entity.enums.OverallResult;
import com.zq.food.entity.enums.QualityStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class QualityInspectionService extends ServiceImpl<QualityInspectionMapper, QualityInspection> {

    private final ProductionBatchService productionBatchService;

    @Transactional(rollbackFor = Exception.class)
    public QualityInspection create(InspectionCreateDTO dto) {
        ProductionBatch batch = productionBatchService.getById(dto.getBatchId());
        if (batch == null) {
            throw new BusinessException(ResultCode.BATCH_NOT_EXIST);
        }

        QualityInspection inspection = new QualityInspection();
        BeanUtils.copyProperties(dto, inspection);
        if (inspection.getInspectedAt() == null) {
            inspection.setInspectedAt(LocalDateTime.now());
        }

        this.save(inspection);

        QualityStatus newStatus = OverallResult.PASSED.equals(dto.getOverallResult()) 
                ? QualityStatus.PASSED 
                : QualityStatus.FAILED;
        batch.setQualityStatus(newStatus);
        productionBatchService.updateById(batch);

        log.info("质检记录创建成功: 批次ID={}, 结果={}", dto.getBatchId(), dto.getOverallResult());
        return inspection;
    }

    public List<QualityInspection> findByBatchId(Long batchId) {
        return baseMapper.findByBatchId(batchId);
    }

    public Optional<QualityInspection> findLatestByBatchId(Long batchId) {
        return baseMapper.findLatestByBatchId(batchId);
    }
}
