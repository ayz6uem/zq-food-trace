package com.zq.food.entity.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SupplyChainStatus {

    IN_TRANSIT("IN_TRANSIT", "运输中"),
    RECEIVED("RECEIVED", "已收货"),
    REJECTED("REJECTED", "已拒收");

    @EnumValue
    @JsonValue
    private final String code;
    private final String desc;
}
