package com.zq.food.entity.dto;

import com.zq.food.entity.enums.EnterpriseStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "企业审核DTO")
public class EnterpriseReviewDTO {

    @NotNull(message = "审核状态不能为空")
    @Schema(description = "审核状态")
    private EnterpriseStatus status;

    @Schema(description = "审核意见")
    private String reviewComment;
}
