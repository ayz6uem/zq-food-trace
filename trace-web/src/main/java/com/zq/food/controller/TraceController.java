package com.zq.food.controller;

import com.zq.food.common.result.Result;
import com.zq.food.entity.vo.SupplyChainTimelineItem;
import com.zq.food.entity.vo.TraceResultVO;
import com.zq.food.service.TraceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "溯源查询", description = "消费者溯源查询接口")
@RestController
@RequestMapping("/api/trace")
@RequiredArgsConstructor
public class TraceController {

    private final TraceService traceService;

    @Operation(summary = "溯源查询", description = "根据溯源码查询全链路溯源信息，记录查询日志")
    @GetMapping("/{traceCode}")
    public Result<TraceResultVO> trace(
            @Parameter(description = "溯源码") @PathVariable String traceCode,
            HttpServletRequest request) {
        TraceResultVO result = traceService.trace(traceCode, request);
        return Result.success(result);
    }

    @Operation(summary = "溯源时间线", description = "获取溯源时间线，可视化展示供应链路径")
    @GetMapping("/{traceCode}/timeline")
    public Result<List<SupplyChainTimelineItem>> timeline(
            @Parameter(description = "溯源码") @PathVariable String traceCode,
            HttpServletRequest request) {
        TraceResultVO result = traceService.trace(traceCode, request);
        return Result.success(result.getTimeline());
    }
}
