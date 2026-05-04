package com.zq.food.controller;

import com.zq.food.common.result.Result;
import com.zq.food.entity.SupplyChainRecord;
import com.zq.food.entity.dto.ShipmentCreateDTO;
import com.zq.food.service.SupplyChainService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "供应链管理", description = "发货、收货、拒收接口")
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class SupplyChainController {

    private final SupplyChainService supplyChainService;

    @Operation(summary = "创建发货记录", description = "创建发货记录，质检不合格批次会被拦截")
    @PostMapping("/batches/{batchId}/shipments")
    public Result<SupplyChainRecord> createShipment(
            @Parameter(description = "批次ID") @PathVariable Long batchId,
            @Valid @RequestBody ShipmentCreateDTO dto) {
        dto.setBatchId(batchId);
        SupplyChainRecord record = supplyChainService.createShipment(dto);
        return Result.success("发货成功", record);
    }

    @Operation(summary = "确认收货", description = "确认收货")
    @PutMapping("/shipments/{id}/receive")
    public Result<SupplyChainRecord> receive(@Parameter(description = "发货记录ID") @PathVariable Long id) {
        SupplyChainRecord record = supplyChainService.receive(id);
        return Result.success("收货确认成功", record);
    }

    @Operation(summary = "拒收", description = "拒收货物")
    @PutMapping("/shipments/{id}/reject")
    public Result<SupplyChainRecord> reject(
            @Parameter(description = "发货记录ID") @PathVariable Long id,
            @Parameter(description = "拒收原因") @RequestParam(required = false) String reason) {
        SupplyChainRecord record = supplyChainService.reject(id, reason);
        return Result.success("拒收成功", record);
    }

    @Operation(summary = "获取批次供应链记录", description = "获取批次的所有供应链记录")
    @GetMapping("/batches/{batchId}/shipments")
    public Result<List<SupplyChainRecord>> listByBatchId(@Parameter(description = "批次ID") @PathVariable Long batchId) {
        List<SupplyChainRecord> records = supplyChainService.findByBatchId(batchId);
        return Result.success(records);
    }
}
