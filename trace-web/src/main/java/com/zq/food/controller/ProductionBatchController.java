package com.zq.food.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zq.food.common.result.Result;
import com.zq.food.entity.ProductionBatch;
import com.zq.food.entity.dto.BatchCreateDTO;
import com.zq.food.service.ProductionBatchService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "批次管理", description = "批次创建、查询接口")
@RestController
@RequestMapping("/api/batches")
@RequiredArgsConstructor
public class ProductionBatchController {

    private final ProductionBatchService productionBatchService;

    @Operation(summary = "创建批次", description = "创建生产批次，自动生成溯源码和二维码")
    @PostMapping
    public Result<ProductionBatch> create(@Valid @RequestBody BatchCreateDTO dto) {
        ProductionBatch batch = productionBatchService.create(dto);
        return Result.success("创建成功", batch);
    }

    @Operation(summary = "获取批次详情", description = "根据ID获取批次详情")
    @GetMapping("/{id}/detail")
    public Result<ProductionBatch> getDetail(@Parameter(description = "批次ID") @PathVariable Long id) {
        ProductionBatch batch = productionBatchService.getById(id);
        return Result.success(batch);
    }

    @Operation(summary = "批次列表", description = "分页查询批次列表")
    @GetMapping
    public Result<Page<ProductionBatch>> list(
            @Parameter(description = "当前页") @RequestParam(defaultValue = "1") Integer current,
            @Parameter(description = "每页大小") @RequestParam(defaultValue = "10") Integer size,
            @Parameter(description = "企业ID") @RequestParam(required = false) Long enterpriseId,
            @Parameter(description = "产品ID") @RequestParam(required = false) Long productId) {
        Page<ProductionBatch> page = productionBatchService.page(current, size, enterpriseId, productId);
        return Result.success(page);
    }

    @Operation(summary = "根据溯源码获取批次", description = "根据溯源码获取批次信息")
    @GetMapping("/trace/{traceCode}")
    public Result<ProductionBatch> getByTraceCode(@Parameter(description = "溯源码") @PathVariable String traceCode) {
        ProductionBatch batch = productionBatchService.getByTraceCode(traceCode);
        return Result.success(batch);
    }
}
