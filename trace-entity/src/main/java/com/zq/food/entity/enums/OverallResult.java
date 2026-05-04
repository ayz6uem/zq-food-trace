package com.zq.food.entity.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum OverallResult {

    PASSED("PASSED", "合格"),
    FAILED("FAILED", "不合格");

    @EnumValue
    @JsonValue
    private final String code;
    private final String desc;
}
