package com.zq.food.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.zq.food.entity.enums.QualityStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "t_production_batch", autoResultMap = true)
@Schema(description = "生产批次")
public class ProductionBatch extends BaseEntity {

    @Schema(description = "批次号")
    private String batchNo;

    @Schema(description = "产品ID")
    private Long productId;

    @Schema(description = "企业ID")
    private Long enterpriseId;

    @Schema(description = "生产日期")
    private LocalDate productionDate;

    @Schema(description = "保质期至")
    private LocalDate expiryDate;

    @Schema(description = "数量")
    private Integer quantity;

    @Schema(description = "原料来源批次（JSON数组）")
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<RawMaterialItem> rawMaterials;

    @Schema(description = "生产线")
    private String productionLine;

    @Schema(description = "质量状态")
    private QualityStatus qualityStatus;

    @Schema(description = "溯源码（唯一）")
    private String traceCode;

    @Schema(description = "二维码URL（Base64或文件路径）")
    private String qrCodeUrl;

    @Schema(description = "是否已过期")
    private Integer isExpired;
}
