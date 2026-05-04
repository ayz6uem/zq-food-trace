package com.zq.food.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.zq.food.entity.enums.InspectionType;
import com.zq.food.entity.enums.OverallResult;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "t_quality_inspection", autoResultMap = true)
@Schema(description = "质检记录")
public class QualityInspection extends BaseEntity {

    @Schema(description = "批次ID")
    private Long batchId;

    @Schema(description = "检测员ID")
    private Long inspectorId;

    @Schema(description = "检测类型")
    private InspectionType inspectionType;

    @Schema(description = "检测项目及结果（JSON数组）")
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<InspectionItem> items;

    @Schema(description = "总体判定结果")
    private OverallResult overallResult;

    @Schema(description = "检测报告URL")
    private String reportUrl;

    @Schema(description = "检测时间")
    private LocalDateTime inspectedAt;
}
