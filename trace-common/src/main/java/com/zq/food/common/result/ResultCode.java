package com.zq.food.common.result;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ResultCode {

    SUCCESS(200, "操作成功"),
    FAILED(500, "操作失败"),
    VALIDATE_FAILED(400, "参数校验失败"),
    UNAUTHORIZED(401, "未授权，请登录"),
    FORBIDDEN(403, "没有相关权限"),
    NOT_FOUND(404, "资源不存在"),
    
    ENTERPRISE_NOT_EXIST(1001, "企业不存在"),
    ENTERPRISE_ALREADY_EXIST(1002, "企业已存在"),
    ENTERPRISE_NOT_APPROVED(1003, "企业未审核通过"),
    
    PRODUCT_NOT_EXIST(2001, "产品不存在"),
    
    BATCH_NOT_EXIST(3001, "批次不存在"),
    BATCH_QUALITY_FAILED(3002, "批次质检不合格，无法进入供应链"),
    TRACE_CODE_DUPLICATE(3003, "溯源码重复"),
    
    SUPPLY_CHAIN_NOT_EXIST(4001, "供应链记录不存在"),
    SUPPLY_CHAIN_STATUS_ERROR(4002, "供应链状态错误"),
    
    INSPECTION_NOT_EXIST(5001, "质检记录不存在");

    private final Integer code;
    private final String message;
}
