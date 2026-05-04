package com.zq.food.entity.dto;

import com.zq.food.entity.RawMaterialItem;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@Schema(description = "批次创建DTO")
public class BatchCreateDTO {

    @NotNull(message = "产品ID不能为空")
    @Schema(description = "产品ID")
    private Long productId;

    @NotNull(message = "企业ID不能为空")
    @Schema(description = "企业ID")
    private Long enterpriseId;

    @NotNull(message = "生产日期不能为空")
    @Schema(description = "生产日期")
    private LocalDate productionDate;

    @Schema(description = "保质期至")
    private LocalDate expiryDate;

    @NotNull(message = "数量不能为空")
    @Schema(description = "数量")
    private Integer quantity;

    @Schema(description = "原料来源批次")
    private List<RawMaterialItem> rawMaterials;

    @Schema(description = "生产线")
    private String productionLine;
}
