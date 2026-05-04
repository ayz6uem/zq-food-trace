package com.zq.food.entity.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum EnterpriseType {

    PRODUCER("PRODUCER", "生产企业"),
    PROCESSOR("PROCESSOR", "加工企业"),
    DISTRIBUTOR("DISTRIBUTOR", "经销商"),
    RETAILER("RETAILER", "零售商"),
    RESTAURANT("RESTAURANT", "餐饮企业");

    @EnumValue
    @JsonValue
    private final String code;
    private final String desc;
}
