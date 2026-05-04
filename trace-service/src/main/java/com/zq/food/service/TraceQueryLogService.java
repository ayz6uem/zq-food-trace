package com.zq.food.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zq.food.dao.mapper.TraceQueryLogMapper;
import com.zq.food.entity.TraceQueryLog;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
public class TraceQueryLogService extends ServiceImpl<TraceQueryLogMapper, TraceQueryLog> {

    public void logQuery(String traceCode, HttpServletRequest request) {
        TraceQueryLog logEntry = new TraceQueryLog();
        logEntry.setTraceCode(traceCode);
        logEntry.setQueryIp(getClientIp(request));
        logEntry.setQueryDevice(getDeviceInfo(request));
        logEntry.setQueryLocation("未知");
        logEntry.setQueriedAt(LocalDateTime.now());
        logEntry.setIsAbnormal(0);

        this.save(logEntry);
    }

    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        if (ip != null && ip.contains(",")) {
            ip = ip.split(",")[0].trim();
        }
        return ip;
    }

    private String getDeviceInfo(HttpServletRequest request) {
        String userAgent = request.getHeader("User-Agent");
        if (userAgent == null) {
            return "未知设备";
        }
        if (userAgent.contains("Mobile") || userAgent.contains("Android") || userAgent.contains("iPhone")) {
            return "移动设备";
        }
        return "桌面设备";
    }
}
