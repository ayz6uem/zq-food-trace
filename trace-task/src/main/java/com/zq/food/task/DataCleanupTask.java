package com.zq.food.task;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.zq.food.dao.mapper.TraceQueryLogMapper;
import com.zq.food.entity.TraceQueryLog;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataCleanupTask {

    private final TraceQueryLogMapper traceQueryLogMapper;

    @Value("${trace.log.retention-days:365}")
    private int retentionDays;

    @Scheduled(cron = "0 0 2 * * ?")
    public void cleanupQueryLogs() {
        log.info("开始执行查询日志清理任务...");
        
        LocalDateTime cutoffTime = LocalDateTime.now().minusDays(retentionDays);
        
        LambdaQueryWrapper<TraceQueryLog> wrapper = new LambdaQueryWrapper<>();
        wrapper.lt(TraceQueryLog::getQueriedAt, cutoffTime);
        
        int deleted = traceQueryLogMapper.delete(wrapper);
        
        log.info("查询日志清理任务完成，删除记录: {} 条", deleted);
    }
}
