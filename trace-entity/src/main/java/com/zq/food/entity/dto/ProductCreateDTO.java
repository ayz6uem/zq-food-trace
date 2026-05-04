package com.zq.food.entity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "产品创建DTO")
public class ProductCreateDTO {

    @NotBlank(message = "产品名称不能为空")
    @Schema(description = "产品名称")
    private String name;

    @NotNull(message = "分类ID不能为空")
    @Schema(description = "分类ID")
    private Long categoryId;

    @NotNull(message = "企业ID不能为空")
    @Schema(description = "企业ID")
    private Long enterpriseId;

    @Schema(description = "规格")
    private String specification;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "保质期天数")
    private Integer shelfLifeDays;

    @Schema(description = "存储条件")
    private String storageCondition;

    @Schema(description = "执行标准编号")
    private String standard;
}
