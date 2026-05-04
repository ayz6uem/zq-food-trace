package com.zq.food.entity.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum InspectionType {

    SELF("SELF", "自检"),
    THIRD_PARTY("THIRD_PARTY", "第三方检测"),
    GOVERNMENT("GOVERNMENT", "政府抽检");

    @EnumValue
    @JsonValue
    private final String code;
    private final String desc;
}
