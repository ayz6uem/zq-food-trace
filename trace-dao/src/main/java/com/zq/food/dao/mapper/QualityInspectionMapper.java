package com.zq.food.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zq.food.entity.QualityInspection;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Optional;

@Mapper
public interface QualityInspectionMapper extends BaseMapper<QualityInspection> {

    @Select("SELECT * FROM t_quality_inspection WHERE batch_id = #{batchId} AND deleted = 0 ORDER BY inspected_at DESC")
    List<QualityInspection> findByBatchId(@Param("batchId") Long batchId);

    @Select("SELECT * FROM t_quality_inspection WHERE batch_id = #{batchId} AND deleted = 0 ORDER BY inspected_at DESC LIMIT 1")
    Optional<QualityInspection> findLatestByBatchId(@Param("batchId") Long batchId);
}
