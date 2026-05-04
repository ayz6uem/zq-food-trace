package com.zq.food.entity.vo;

import com.zq.food.entity.InspectionItem;
import com.zq.food.entity.RawMaterialItem;
import com.zq.food.entity.enums.QualityStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Schema(description = "溯源查询结果")
public class TraceResultVO {

    @Schema(description = "溯源码")
    private String traceCode;

    @Schema(description = "产品信息")
    private ProductInfo productInfo;

    @Schema(description = "生产企业信息")
    private EnterpriseInfo enterpriseInfo;

    @Schema(description = "生产批次信息")
    private BatchInfo batchInfo;

    @Schema(description = "质检信息")
    private InspectionInfo inspectionInfo;

    @Schema(description = "原料来源")
    private List<RawMaterialItem> rawMaterials;

    @Schema(description = "供应链时间线")
    private List<SupplyChainTimelineItem> timeline;

    @Data
    @Schema(description = "产品信息")
    public static class ProductInfo {
        private Long id;
        private String name;
        private String specification;
        private String unit;
        private String standard;
        private String categoryName;
    }

    @Data
    @Schema(description = "企业信息")
    public static class EnterpriseInfo {
        private Long id;
        private String name;
        private String unifiedSocialCreditCode;
        private String address;
        private String licenseNo;
    }

    @Data
    @Schema(description = "批次信息")
    public static class BatchInfo {
        private Long id;
        private String batchNo;
        private LocalDate productionDate;
        private LocalDate expiryDate;
        private Integer quantity;
        private String productionLine;
        private QualityStatus qualityStatus;
        private LocalDateTime createdAt;
    }

    @Data
    @Schema(description = "质检信息")
    public static class InspectionInfo {
        private Long id;
        private String inspectionType;
        private String overallResult;
        private String reportUrl;
        private LocalDateTime inspectedAt;
        private List<InspectionItem> items;
    }
}
