package com.zq.food.entity.dto;

import com.zq.food.entity.InspectionItem;
import com.zq.food.entity.enums.InspectionType;
import com.zq.food.entity.enums.OverallResult;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Schema(description = "质检记录创建DTO")
public class InspectionCreateDTO {

    @NotNull(message = "批次ID不能为空")
    @Schema(description = "批次ID")
    private Long batchId;

    @Schema(description = "检测员ID")
    private Long inspectorId;

    @NotNull(message = "检测类型不能为空")
    @Schema(description = "检测类型")
    private InspectionType inspectionType;

    @Schema(description = "检测项目及结果")
    private List<InspectionItem> items;

    @NotNull(message = "总体判定结果不能为空")
    @Schema(description = "总体判定结果")
    private OverallResult overallResult;

    @Schema(description = "检测报告URL")
    private String reportUrl;

    @Schema(description = "检测时间")
    private LocalDateTime inspectedAt;
}
