package com.zq.food.task;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.zq.food.entity.ProductionBatch;
import com.zq.food.service.ProductionBatchService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Slf4j
@Component
@RequiredArgsConstructor
public class BatchExpiryCheckTask {

    private final ProductionBatchService productionBatchService;

    @Scheduled(cron = "0 0 1 * * ?")
    public void checkExpiredBatches() {
        log.info("开始执行批次过期检测任务...");
        
        LocalDate today = LocalDate.now();
        
        LambdaUpdateWrapper<ProductionBatch> wrapper = new LambdaUpdateWrapper<>();
        wrapper.lt(ProductionBatch::getExpiryDate, today)
               .eq(ProductionBatch::getIsExpired, 0)
               .set(ProductionBatch::getIsExpired, 1);
        
        int updated = productionBatchService.getBaseMapper().update(null, wrapper);
        
        log.info("批次过期检测任务完成，标记过期批次: {} 个", updated);
    }
}
