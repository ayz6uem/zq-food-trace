package com.zq.food.service;

import com.zq.food.common.exception.BusinessException;
import com.zq.food.entity.Enterprise;
import com.zq.food.entity.Product;
import com.zq.food.entity.ProductCategory;
import com.zq.food.entity.ProductionBatch;
import com.zq.food.entity.QualityInspection;
import com.zq.food.entity.SupplyChainRecord;
import com.zq.food.entity.enums.SupplyChainStatus;
import com.zq.food.entity.vo.SupplyChainTimelineItem;
import com.zq.food.entity.vo.TraceResultVO;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class TraceService {

    private final ProductionBatchService productionBatchService;
    private final ProductService productService;
    private final EnterpriseService enterpriseService;
    private final ProductCategoryService productCategoryService;
    private final QualityInspectionService qualityInspectionService;
    private final SupplyChainService supplyChainService;
    private final TraceQueryLogService traceQueryLogService;

    @Transactional(rollbackFor = Exception.class)
    public TraceResultVO trace(String traceCode, HttpServletRequest request) {
        log.info("溯源查询: traceCode={}", traceCode);

        traceQueryLogService.logQuery(traceCode, request);

        ProductionBatch batch = productionBatchService.getByTraceCode(traceCode);
        
        TraceResultVO result = new TraceResultVO();
        result.setTraceCode(traceCode);

        Product product = productService.getById(batch.getProductId());
        if (product != null) {
            TraceResultVO.ProductInfo productInfo = new TraceResultVO.ProductInfo();
            productInfo.setId(product.getId());
            productInfo.setName(product.getName());
            productInfo.setSpecification(product.getSpecification());
            productInfo.setUnit(product.getUnit());
            productInfo.setStandard(product.getStandard());
            
            if (product.getCategoryId() != null) {
                ProductCategory category = productCategoryService.getById(product.getCategoryId());
                if (category != null) {
                    productInfo.setCategoryName(category.getName());
                }
            }
            result.setProductInfo(productInfo);
        }

        Enterprise enterprise = enterpriseService.getById(batch.getEnterpriseId());
        if (enterprise != null) {
            TraceResultVO.EnterpriseInfo enterpriseInfo = new TraceResultVO.EnterpriseInfo();
            enterpriseInfo.setId(enterprise.getId());
            enterpriseInfo.setName(enterprise.getName());
            enterpriseInfo.setUnifiedSocialCreditCode(enterprise.getUnifiedSocialCreditCode());
            enterpriseInfo.setAddress(enterprise.getAddress());
            enterpriseInfo.setLicenseNo(enterprise.getLicenseNo());
            result.setEnterpriseInfo(enterpriseInfo);
        }

        TraceResultVO.BatchInfo batchInfo = new TraceResultVO.BatchInfo();
        batchInfo.setId(batch.getId());
        batchInfo.setBatchNo(batch.getBatchNo());
        batchInfo.setProductionDate(batch.getProductionDate());
        batchInfo.setExpiryDate(batch.getExpiryDate());
        batchInfo.setQuantity(batch.getQuantity());
        batchInfo.setProductionLine(batch.getProductionLine());
        batchInfo.setQualityStatus(batch.getQualityStatus());
        batchInfo.setCreatedAt(batch.getCreatedAt());
        result.setBatchInfo(batchInfo);

        result.setRawMaterials(batch.getRawMaterials());

        qualityInspectionService.findLatestByBatchId(batch.getId()).ifPresent(inspection -> {
            TraceResultVO.InspectionInfo inspectionInfo = new TraceResultVO.InspectionInfo();
            inspectionInfo.setId(inspection.getId());
            inspectionInfo.setInspectionType(inspection.getInspectionType() != null 
                    ? inspection.getInspectionType().getDesc() : null);
            inspectionInfo.setOverallResult(inspection.getOverallResult() != null 
                    ? inspection.getOverallResult().getDesc() : null);
            inspectionInfo.setReportUrl(inspection.getReportUrl());
            inspectionInfo.setInspectedAt(inspection.getInspectedAt());
            inspectionInfo.setItems(inspection.getItems());
            result.setInspectionInfo(inspectionInfo);
        });

        result.setTimeline(buildTimeline(batch));

        return result;
    }

    private List<SupplyChainTimelineItem> buildTimeline(ProductionBatch batch) {
        List<SupplyChainTimelineItem> timeline = new ArrayList<>();
        
        Enterprise producer = enterpriseService.getById(batch.getEnterpriseId());
        String producerName = producer != null ? producer.getName() : "生产企业";
        
        SupplyChainTimelineItem producedItem = new SupplyChainTimelineItem();
        producedItem.setSequence(1);
        producedItem.setNodeType("PRODUCED");
        producedItem.setNodeName("生产完成");
        producedItem.setEnterpriseId(batch.getEnterpriseId());
        producedItem.setEnterpriseName(producerName);
        producedItem.setBatchNo(batch.getBatchNo());
        producedItem.setTime(batch.getCreatedAt());
        producedItem.setDescription(producerName + " 完成生产");
        timeline.add(producedItem);

        List<SupplyChainRecord> records = supplyChainService.findByBatchId(batch.getId());
        int sequence = 2;
        for (SupplyChainRecord record : records) {
            Enterprise fromEnt = enterpriseService.getById(record.getFromEnterpriseId());
            Enterprise toEnt = enterpriseService.getById(record.getToEnterpriseId());
            String fromName = fromEnt != null ? fromEnt.getName() : "发货企业";
            String toName = toEnt != null ? toEnt.getName() : "收货企业";

            SupplyChainTimelineItem shipItem = new SupplyChainTimelineItem();
            shipItem.setSequence(sequence++);
            shipItem.setNodeType("SHIPPED");
            shipItem.setNodeName("发货");
            shipItem.setEnterpriseId(record.getFromEnterpriseId());
            shipItem.setEnterpriseName(fromName);
            shipItem.setBatchNo(batch.getBatchNo());
            shipItem.setTime(record.getCreatedAt());
            shipItem.setStatus(record.getStatus());
            shipItem.setDescription(fromName + " 发货至 " + toName);
            timeline.add(shipItem);

            if (SupplyChainStatus.RECEIVED.equals(record.getStatus()) || SupplyChainStatus.REJECTED.equals(record.getStatus())) {
                SupplyChainTimelineItem receiveItem = new SupplyChainTimelineItem();
                receiveItem.setSequence(sequence++);
                receiveItem.setNodeType(SupplyChainStatus.RECEIVED.equals(record.getStatus()) ? "RECEIVED" : "REJECTED");
                receiveItem.setNodeName(SupplyChainStatus.RECEIVED.equals(record.getStatus()) ? "收货确认" : "拒收");
                receiveItem.setEnterpriseId(record.getToEnterpriseId());
                receiveItem.setEnterpriseName(toName);
                receiveItem.setBatchNo(batch.getBatchNo());
                receiveItem.setTime(record.getReceivedAt());
                receiveItem.setStatus(record.getStatus());
                receiveItem.setDescription(toName + (SupplyChainStatus.RECEIVED.equals(record.getStatus()) ? " 已收货" : " 已拒收"));
                timeline.add(receiveItem);
            }
        }

        return timeline;
    }
}
