package com.zq.food.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "检测项目")
public class InspectionItem implements Serializable {

    @Schema(description = "检测项目名称（如：农药残留、重金属、微生物）")
    private String itemName;

    @Schema(description = "检测项目代码")
    private String itemCode;

    @Schema(description = "检测值")
    private BigDecimal value;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "标准限值")
    private String limitValue;

    @Schema(description = "检测结果（合格/不合格）")
    private String result;

    @Schema(description = "检测方法")
    private String method;
}
