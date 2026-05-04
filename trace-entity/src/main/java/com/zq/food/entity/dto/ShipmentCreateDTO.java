package com.zq.food.entity.dto;

import com.zq.food.entity.TransportInfo;
import com.zq.food.entity.enums.TransferType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "发货记录创建DTO")
public class ShipmentCreateDTO {

    @NotNull(message = "批次ID不能为空")
    @Schema(description = "批次ID")
    private Long batchId;

    @NotNull(message = "发货企业ID不能为空")
    @Schema(description = "发货企业ID")
    private Long fromEnterpriseId;

    @NotNull(message = "收货企业ID不能为空")
    @Schema(description = "收货企业ID")
    private Long toEnterpriseId;

    @Schema(description = "转移类型")
    private TransferType transferType;

    @NotNull(message = "数量不能为空")
    @Schema(description = "数量")
    private Integer quantity;

    @Schema(description = "运输温度")
    private BigDecimal temperature;

    @Schema(description = "运输信息")
    private TransportInfo transportInfo;
}
