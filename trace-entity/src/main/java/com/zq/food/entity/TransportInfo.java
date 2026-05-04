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
@Schema(description = "运输信息")
public class TransportInfo implements Serializable {

    @Schema(description = "运输方式")
    private String transportMethod;

    @Schema(description = "车牌号")
    private String vehicleNo;

    @Schema(description = "司机姓名")
    private String driverName;

    @Schema(description = "司机电话")
    private String driverPhone;

    @Schema(description = "发货地址")
    private String fromAddress;

    @Schema(description = "收货地址")
    private String toAddress;

    @Schema(description = "预计到达时间")
    private String estimatedArrivalTime;

    @Schema(description = "冷链设备编号")
    private String coldChainEquipmentNo;
}
