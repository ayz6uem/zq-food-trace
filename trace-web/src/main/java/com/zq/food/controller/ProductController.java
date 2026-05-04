package com.zq.food.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zq.food.common.result.Result;
import com.zq.food.entity.Product;
import com.zq.food.entity.dto.ProductCreateDTO;
import com.zq.food.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "产品管理", description = "产品添加、查询接口")
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @Operation(summary = "添加产品", description = "企业添加产品")
    @PostMapping
    public Result<Product> create(@Valid @RequestBody ProductCreateDTO dto) {
        Product product = productService.create(dto);
        return Result.success("添加成功", product);
    }

    @Operation(summary = "获取产品详情", description = "根据ID获取产品详情")
    @GetMapping("/{id}")
    public Result<Product> getById(@Parameter(description = "产品ID") @PathVariable Long id) {
        Product product = productService.getById(id);
        return Result.success(product);
    }

    @Operation(summary = "产品列表", description = "分页查询产品列表")
    @GetMapping
    public Result<Page<Product>> list(
            @Parameter(description = "当前页") @RequestParam(defaultValue = "1") Integer current,
            @Parameter(description = "每页大小") @RequestParam(defaultValue = "10") Integer size,
            @Parameter(description = "企业ID") @RequestParam(required = false) Long enterpriseId,
            @Parameter(description = "分类ID") @RequestParam(required = false) Long categoryId) {
        Page<Product> page = productService.page(current, size, enterpriseId, categoryId);
        return Result.success(page);
    }
}
