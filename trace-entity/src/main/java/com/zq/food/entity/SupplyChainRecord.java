package com.zq.food.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.zq.food.entity.enums.SupplyChainStatus;
import com.zq.food.entity.enums.TransferType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "t_supply_chain_record", autoResultMap = true)
@Schema(description = "供应链记录")
public class SupplyChainRecord extends BaseEntity {

    @Schema(description = "批次ID")
    private Long batchId;

    @Schema(description = "发货企业ID")
    private Long fromEnterpriseId;

    @Schema(description = "收货企业ID")
    private Long toEnterpriseId;

    @Schema(description = "转移类型")
    private TransferType transferType;

    @Schema(description = "数量")
    private Integer quantity;

    @Schema(description = "运输温度")
    private BigDecimal temperature;

    @Schema(description = "运输信息（JSON）")
    @TableField(typeHandler = JacksonTypeHandler.class)
    private TransportInfo transportInfo;

    @Schema(description = "收货时间")
    private LocalDateTime receivedAt;

    @Schema(description = "状态")
    private SupplyChainStatus status;
}
