package com.zq.food.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zq.food.entity.ProductionBatch;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.Optional;

@Mapper
public interface ProductionBatchMapper extends BaseMapper<ProductionBatch> {

    @Select("SELECT * FROM t_production_batch WHERE trace_code = #{traceCode} AND deleted = 0")
    Optional<ProductionBatch> findByTraceCode(@Param("traceCode") String traceCode);

    @Select("SELECT COUNT(*) FROM t_production_batch WHERE enterprise_id = #{enterpriseId} AND product_id = #{productId} AND DATE(created_at) = #{dateStr} AND deleted = 0")
    int countByEnterpriseAndProductAndDate(@Param("enterpriseId") Long enterpriseId, 
                                             @Param("productId") Long productId, 
                                             @Param("dateStr") String dateStr);
}
