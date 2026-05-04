package com.zq.food.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zq.food.entity.TraceQueryLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface TraceQueryLogMapper extends BaseMapper<TraceQueryLog> {

    @Select("SELECT * FROM t_trace_query_log WHERE trace_code = #{traceCode} AND deleted = 0 ORDER BY queried_at DESC")
    List<TraceQueryLog> findByTraceCode(@Param("traceCode") String traceCode);

    @Select("SELECT COUNT(*) FROM t_trace_query_log WHERE queried_at >= #{startTime} AND queried_at < #{endTime} AND deleted = 0")
    long countByTimeRange(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    @Select("SELECT trace_code, COUNT(*) as query_count FROM t_trace_query_log " +
            "WHERE queried_at >= #{startTime} AND queried_at < #{endTime} AND deleted = 0 " +
            "GROUP BY trace_code ORDER BY query_count DESC LIMIT #{limit}")
    List<org.apache.ibatis.annotations.MapKey> findHotProducts(@Param("startTime") LocalDateTime startTime, 
                                                                  @Param("endTime") LocalDateTime endTime, 
                                                                  @Param("limit") int limit);
}
