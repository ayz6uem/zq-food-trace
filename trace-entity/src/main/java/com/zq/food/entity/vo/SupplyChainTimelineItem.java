package com.zq.food.entity.vo;

import com.zq.food.entity.enums.SupplyChainStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(description = "供应链时间线项")
public class SupplyChainTimelineItem {

    @Schema(description = "时间线序号")
    private Integer sequence;

    @Schema(description = "节点类型（PRODUCED/SHIPPED/RECEIVED）")
    private String nodeType;

    @Schema(description = "节点名称")
    private String nodeName;

    @Schema(description = "企业ID")
    private Long enterpriseId;

    @Schema(description = "企业名称")
    private String enterpriseName;

    @Schema(description = "批次号")
    private String batchNo;

    @Schema(description = "时间")
    private LocalDateTime time;

    @Schema(description = "状态")
    private SupplyChainStatus status;

    @Schema(description = "描述")
    private String description;
}
