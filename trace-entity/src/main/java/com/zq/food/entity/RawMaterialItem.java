package com.zq.food.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "原料来源批次项")
public class RawMaterialItem implements Serializable {

    @Schema(description = "原料批次ID")
    private Long batchId;

    @Schema(description = "原料批次号")
    private String batchNo;

    @Schema(description = "原料名称")
    private String productName;

    @Schema(description = "供应商企业ID")
    private Long supplierId;

    @Schema(description = "供应商名称")
    private String supplierName;

    @Schema(description = "使用数量")
    private Integer quantity;
}
