package com.zq.food.controller;

import com.zq.food.common.result.Result;
import com.zq.food.entity.QualityInspection;
import com.zq.food.entity.dto.InspectionCreateDTO;
import com.zq.food.service.QualityInspectionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "质检管理", description = "质检记录录入、查询接口")
@RestController
@RequestMapping("/api/batches/{batchId}/inspections")
@RequiredArgsConstructor
public class QualityInspectionController {

    private final QualityInspectionService qualityInspectionService;

    @Operation(summary = "录入质检记录", description = "为批次录入质检记录，自动更新批次质量状态")
    @PostMapping
    public Result<QualityInspection> create(
            @Parameter(description = "批次ID") @PathVariable Long batchId,
            @Valid @RequestBody InspectionCreateDTO dto) {
        dto.setBatchId(batchId);
        QualityInspection inspection = qualityInspectionService.create(dto);
        return Result.success("录入成功", inspection);
    }

    @Operation(summary = "获取批次质检记录", description = "获取批次的所有质检记录")
    @GetMapping
    public Result<List<QualityInspection>> listByBatchId(@Parameter(description = "批次ID") @PathVariable Long batchId) {
        List<QualityInspection> inspections = qualityInspectionService.findByBatchId(batchId);
        return Result.success(inspections);
    }

    @Operation(summary = "获取最新质检记录", description = "获取批次的最新质检记录")
    @GetMapping("/latest")
    public Result<QualityInspection> getLatest(@Parameter(description = "批次ID") @PathVariable Long batchId) {
        return qualityInspectionService.findLatestByBatchId(batchId)
                .map(Result::success)
                .orElse(Result.success(null));
    }
}
