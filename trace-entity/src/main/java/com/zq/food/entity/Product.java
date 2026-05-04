package com.zq.food.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_product")
@Schema(description = "产品信息")
public class Product extends BaseEntity {

    @Schema(description = "产品名称")
    private String name;

    @Schema(description = "分类ID")
    private Long categoryId;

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

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "产品代码（用于生成批次号）")
    private String productCode;
}
