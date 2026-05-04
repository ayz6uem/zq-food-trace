package com.zq.food.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zq.food.entity.SupplyChainRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SupplyChainRecordMapper extends BaseMapper<SupplyChainRecord> {

    @Select("SELECT * FROM t_supply_chain_record WHERE batch_id = #{batchId} AND deleted = 0 ORDER BY created_at ASC")
    List<SupplyChainRecord> findByBatchId(@Param("batchId") Long batchId);

    @Select("SELECT * FROM t_supply_chain_record WHERE from_enterprise_id = #{enterpriseId} AND deleted = 0 ORDER BY created_at DESC")
    List<SupplyChainRecord> findByFromEnterpriseId(@Param("enterpriseId") Long enterpriseId);

    @Select("SELECT * FROM t_supply_chain_record WHERE to_enterprise_id = #{enterpriseId} AND deleted = 0 ORDER BY created_at DESC")
    List<SupplyChainRecord> findByToEnterpriseId(@Param("enterpriseId") Long enterpriseId);

    @Select("SELECT scr.* FROM t_supply_chain_record scr " +
            "INNER JOIN t_production_batch pb ON scr.batch_id = pb.id " +
            "WHERE pb.trace_code = #{traceCode} AND scr.deleted = 0 " +
            "ORDER BY scr.created_at ASC")
    List<SupplyChainRecord> findByTraceCode(@Param("traceCode") String traceCode);
}
