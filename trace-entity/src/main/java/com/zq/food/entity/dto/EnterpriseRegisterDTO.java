package com.zq.food.entity.dto;

import com.zq.food.entity.enums.EnterpriseType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
@Schema(description = "企业注册DTO")
public class EnterpriseRegisterDTO {

    @NotBlank(message = "企业名称不能为空")
    @Schema(description = "企业名称")
    private String name;

    @NotBlank(message = "统一社会信用代码不能为空")
    @Schema(description = "统一社会信用代码")
    private String unifiedSocialCreditCode;

    @NotNull(message = "企业类型不能为空")
    @Schema(description = "企业类型")
    private EnterpriseType type;

    @Schema(description = "地址")
    private String address;

    @Schema(description = "联系人姓名")
    private String contactName;

    @Schema(description = "联系电话")
    private String contactPhone;

    @Schema(description = "营业执照编号")
    private String licenseNo;

    @Schema(description = "营业执照有效期")
    private LocalDate licenseExpiry;
}
