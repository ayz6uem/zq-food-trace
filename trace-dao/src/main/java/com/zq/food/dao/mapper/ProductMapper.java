package com.zq.food.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zq.food.entity.Product;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProductMapper extends BaseMapper<Product> {
}
