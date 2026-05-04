package com.zq.food.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.zq.food.entity.enums.EnterpriseStatus;
import com.zq.food.entity.enums.EnterpriseType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_enterprise")
@Schema(description = "企业信息")
public class Enterprise extends BaseEntity {

    @Schema(description = "企业名称")
    private String name;

    @Schema(description = "统一社会信用代码")
    private String unifiedSocialCreditCode;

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

    @Schema(description = "企业状态")
    private EnterpriseStatus status;

    @Schema(description = "企业代码（用于生成批次号）")
    private String enterpriseCode;

    @Schema(description = "信用评分")
    private Integer creditScore;
}
