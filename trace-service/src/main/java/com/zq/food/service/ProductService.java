package com.zq.food.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zq.food.common.exception.BusinessException;
import com.zq.food.common.result.ResultCode;
import com.zq.food.dao.mapper.ProductMapper;
import com.zq.food.entity.Product;
import com.zq.food.entity.ProductCategory;
import com.zq.food.entity.dto.ProductCreateDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Random;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService extends ServiceImpl<ProductMapper, Product> {

    private final EnterpriseService enterpriseService;
    private final ProductCategoryService productCategoryService;
    private final Random random = new Random();

    @Transactional(rollbackFor = Exception.class)
    public Product create(ProductCreateDTO dto) {
        enterpriseService.getApprovedEnterprise(dto.getEnterpriseId());
        
        ProductCategory category = productCategoryService.getById(dto.getCategoryId());
        if (category == null) {
            throw new BusinessException("产品分类不存在");
        }

        Product product = new Product();
        BeanUtils.copyProperties(dto, product);
        product.setStatus(1);
        product.setProductCode(generateProductCode());

        this.save(product);
        log.info("产品创建成功: {}", product.getName());
        return product;
    }

    public Page<Product> page(Integer current, Integer size, Long enterpriseId, Long categoryId) {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        if (enterpriseId != null) {
            wrapper.eq(Product::getEnterpriseId, enterpriseId);
        }
        if (categoryId != null) {
            wrapper.eq(Product::getCategoryId, categoryId);
        }
        wrapper.orderByDesc(Product::getCreatedAt);
        return this.page(new Page<>(current, size), wrapper);
    }

    private String generateProductCode() {
        StringBuilder sb = new StringBuilder(4);
        for (int i = 0; i < 4; i++) {
            sb.append((char) ('A' + random.nextInt(26)));
        }
        return sb.toString();
    }
}
