package com.zq.food.entity.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TransferType {

    RAW_MATERIAL("RAW_MATERIAL", "原料"),
    SEMI_FINISHED("SEMI_FINISHED", "半成品"),
    FINISHED("FINISHED", "成品");

    @EnumValue
    @JsonValue
    private final String code;
    private final String desc;
}
