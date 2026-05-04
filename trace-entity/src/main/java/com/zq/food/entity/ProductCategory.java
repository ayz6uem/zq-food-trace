package com.zq.food.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.zq.food.entity.enums.RiskLevel;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_product_category")
@Schema(description = "产品分类")
public class ProductCategory extends BaseEntity {

    @Schema(description = "分类名称")
    private String name;

    @Schema(description = "父分类ID")
    private Long parentId;

    @Schema(description = "风险等级")
    private RiskLevel riskLevel;

    @Schema(description = "分类代码（用于生成批次号）")
    private String categoryCode;
}
