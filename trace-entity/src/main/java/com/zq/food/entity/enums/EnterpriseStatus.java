package com.zq.food.entity.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum EnterpriseStatus {

    PENDING("PENDING", "待审核"),
    APPROVED("APPROVED", "已通过"),
    SUSPENDED("SUSPENDED", "已暂停");

    @EnumValue
    @JsonValue
    private final String code;
    private final String desc;
}
