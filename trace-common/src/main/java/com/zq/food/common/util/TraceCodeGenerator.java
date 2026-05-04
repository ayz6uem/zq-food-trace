package com.zq.food.common.util;

import com.zq.food.common.constant.CommonConstant;
import org.springframework.data.redis.core.RedisTemplate;

import java.security.SecureRandom;
import java.util.concurrent.TimeUnit;

public class TraceCodeGenerator {

    private static final SecureRandom RANDOM = new SecureRandom();

    public static String generateTraceCode() {
        StringBuilder sb = new StringBuilder(CommonConstant.TRACE_CODE_LENGTH);
        for (int i = 0; i < CommonConstant.TRACE_CODE_LENGTH; i++) {
            sb.append(CommonConstant.TRACE_CODE_CHARS.charAt(
                    RANDOM.nextInt(CommonConstant.TRACE_CODE_CHARS.length())
            ));
        }
        return sb.toString();
    }

    public static String generateUniqueTraceCode(RedisTemplate<String, Object> redisTemplate, int maxRetry) {
        for (int i = 0; i < maxRetry; i++) {
            String traceCode = generateTraceCode();
            String key = CommonConstant.TRACE_CODE_PREFIX + traceCode;
            
            Boolean success = redisTemplate.opsForValue()
                    .setIfAbsent(key, System.currentTimeMillis(), 1, TimeUnit.DAYS);
            
            if (Boolean.TRUE.equals(success)) {
                return traceCode;
            }
        }
        throw new RuntimeException("生成唯一溯源码失败，已重试" + maxRetry + "次");
    }

    public static String generateBatchNo(String enterpriseCode, String productCode, String dateStr, int sequence) {
        String sequenceStr = String.format("%0" + CommonConstant.BATCH_NO_SEQUENCE_LENGTH + "d", sequence);
        return String.format("%s-%s-%s-%s", 
                enterpriseCode, 
                productCode, 
                dateStr, 
                sequenceStr);
    }
}
