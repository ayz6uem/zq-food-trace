package com.zq.food.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zq.food.common.result.Result;
import com.zq.food.entity.Enterprise;
import com.zq.food.entity.dto.EnterpriseRegisterDTO;
import com.zq.food.entity.dto.EnterpriseReviewDTO;
import com.zq.food.entity.enums.EnterpriseStatus;
import com.zq.food.service.EnterpriseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "企业管理", description = "企业注册、审核、查询接口")
@RestController
@RequestMapping("/api/enterprises")
@RequiredArgsConstructor
public class EnterpriseController {

    private final EnterpriseService enterpriseService;

    @Operation(summary = "企业注册", description = "企业提交注册申请")
    @PostMapping
    public Result<Enterprise> register(@Valid @RequestBody EnterpriseRegisterDTO dto) {
        Enterprise enterprise = enterpriseService.register(dto);
        return Result.success("注册成功", enterprise);
    }

    @Operation(summary = "审核企业", description = "监管后台审核企业")
    @PutMapping("/{id}/review")
    public Result<Enterprise> review(
            @Parameter(description = "企业ID") @PathVariable Long id,
            @Valid @RequestBody EnterpriseReviewDTO dto) {
        Enterprise enterprise = enterpriseService.review(id, dto);
        return Result.success("审核完成", enterprise);
    }

    @Operation(summary = "获取企业详情", description = "根据ID获取企业详情")
    @GetMapping("/{id}")
    public Result<Enterprise> getById(@Parameter(description = "企业ID") @PathVariable Long id) {
        Enterprise enterprise = enterpriseService.getById(id);
        return Result.success(enterprise);
    }

    @Operation(summary = "企业列表", description = "分页查询企业列表")
    @GetMapping
    public Result<Page<Enterprise>> list(
            @Parameter(description = "当前页") @RequestParam(defaultValue = "1") Integer current,
            @Parameter(description = "每页大小") @RequestParam(defaultValue = "10") Integer size,
            @Parameter(description = "企业名称（模糊）") @RequestParam(required = false) String name,
            @Parameter(description = "企业状态") @RequestParam(required = false) EnterpriseStatus status) {
        Page<Enterprise> page = enterpriseService.page(current, size, name, status);
        return Result.success(page);
    }
}
