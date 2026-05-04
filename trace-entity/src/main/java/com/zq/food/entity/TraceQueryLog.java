package com.zq.food.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_trace_query_log")
@Schema(description = "溯源查询日志")
public class TraceQueryLog extends BaseEntity {

    @Schema(description = "溯源码")
    private String traceCode;

    @Schema(description = "查询IP")
    private String queryIp;

    @Schema(description = "查询地点")
    private String queryLocation;

    @Schema(description = "查询设备")
    private String queryDevice;

    @Schema(description = "查询时间")
    private LocalDateTime queriedAt;

    @Schema(description = "是否异常查询")
    private Integer isAbnormal;

    @Schema(description = "异常原因")
    private String abnormalReason;
}
