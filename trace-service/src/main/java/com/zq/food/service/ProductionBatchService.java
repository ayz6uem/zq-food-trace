package com.zq.food.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zq.food.common.constant.CommonConstant;
import com.zq.food.common.exception.BusinessException;
import com.zq.food.common.result.ResultCode;
import com.zq.food.common.util.QRCodeUtil;
import com.zq.food.common.util.TraceCodeGenerator;
import com.zq.food.dao.mapper.ProductionBatchMapper;
import com.zq.food.entity.Enterprise;
import com.zq.food.entity.Product;
import com.zq.food.entity.ProductionBatch;
import com.zq.food.entity.QualityInspection;
import com.zq.food.entity.SupplyChainRecord;
import com.zq.food.entity.dto.BatchCreateDTO;
import com.zq.food.entity.enums.QualityStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductionBatchService extends ServiceImpl<ProductionBatchMapper, ProductionBatch> {

    private final EnterpriseService enterpriseService;
    private final ProductService productService;
    private final QualityInspectionService qualityInspectionService;
    private final SupplyChainService supplyChainService;
    private final RedisTemplate<String, Object> redisTemplate;

    @Value("${trace.base-url:http://localhost:8080}")
    private String baseUrl;

    private static final DateTimeFormatter BATCH_DATE_FORMATTER = DateTimeFormatter.ofPattern(CommonConstant.BATCH_NO_DATE_PATTERN);

    @Transactional(rollbackFor = Exception.class)
    public ProductionBatch create(BatchCreateDTO dto) {
        Enterprise enterprise = enterpriseService.getApprovedEnterprise(dto.getEnterpriseId());
        Product product = productService.getById(dto.getProductId());
        if (product == null) {
            throw new BusinessException(ResultCode.PRODUCT_NOT_EXIST);
        }

        LocalDate productionDate = dto.getProductionDate();
        LocalDate expiryDate = dto.getExpiryDate();
        if (expiryDate == null && product.getShelfLifeDays() != null) {
            expiryDate = productionDate.plusDays(product.getShelfLifeDays());
        }

        String batchNo = generateBatchNo(enterprise.getEnterpriseCode(), product.getProductCode(), productionDate);
        String traceCode = TraceCodeGenerator.generateUniqueTraceCode(redisTemplate, 10);
        String qrCodeContent = QRCodeUtil.generateTraceQRCodeUrl(baseUrl, traceCode);
        String qrCodeBase64 = QRCodeUtil.generateQRCodeBase64(qrCodeContent);

        ProductionBatch batch = new ProductionBatch();
        batch.setBatchNo(batchNo);
        batch.setProductId(dto.getProductId());
        batch.setEnterpriseId(dto.getEnterpriseId());
        batch.setProductionDate(productionDate);
        batch.setExpiryDate(expiryDate);
        batch.setQuantity(dto.getQuantity());
        batch.setRawMaterials(dto.getRawMaterials());
        batch.setProductionLine(dto.getProductionLine());
        batch.setQualityStatus(QualityStatus.UNTESTED);
        batch.setTraceCode(traceCode);
        batch.setQrCodeUrl(qrCodeBase64);
        batch.setIsExpired(0);

        this.save(batch);
        log.info("批次创建成功: 批次号={}, 溯源码={}", batchNo, traceCode);
        return batch;
    }

    public ProductionBatch getByTraceCode(String traceCode) {
        return baseMapper.findByTraceCode(traceCode)
                .orElseThrow(() -> new BusinessException(ResultCode.BATCH_NOT_EXIST));
    }

    public Page<ProductionBatch> page(Integer current, Integer size, Long enterpriseId, Long productId) {
        LambdaQueryWrapper<ProductionBatch> wrapper = new LambdaQueryWrapper<>();
        if (enterpriseId != null) {
            wrapper.eq(ProductionBatch::getEnterpriseId, enterpriseId);
        }
        if (productId != null) {
            wrapper.eq(ProductionBatch::getProductId, productId);
        }
        wrapper.orderByDesc(ProductionBatch::getCreatedAt);
        return this.page(new Page<>(current, size), wrapper);
    }

    public void checkBatchQualityForSupplyChain(ProductionBatch batch) {
        if (QualityStatus.FAILED.equals(batch.getQualityStatus())) {
            throw new BusinessException(ResultCode.BATCH_QUALITY_FAILED);
        }
    }

    private String generateBatchNo(String enterpriseCode, String productCode, LocalDate productionDate) {
        String dateStr = productionDate.format(BATCH_DATE_FORMATTER);
        int count = baseMapper.countByEnterpriseAndProductAndDate(
                Long.parseLong(enterpriseCode.replaceAll("[^0-9]", "0")),
                Long.parseLong(productCode.replaceAll("[^0-9]", "0")),
                dateStr
        );
        int sequence = count + 1;
        return TraceCodeGenerator.generateBatchNo(enterpriseCode, productCode, dateStr, sequence);
    }
}
