package com.zq.food.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zq.food.dao.mapper.ProductCategoryMapper;
import com.zq.food.entity.ProductCategory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ProductCategoryService extends ServiceImpl<ProductCategoryMapper, ProductCategory> {
}
