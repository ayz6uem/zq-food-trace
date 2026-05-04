CREATE DATABASE IF NOT EXISTS food_trace DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE food_trace;

CREATE TABLE IF NOT EXISTS t_enterprise (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    name VARCHAR(200) NOT NULL COMMENT '企业名称',
    unified_social_credit_code VARCHAR(18) NOT NULL COMMENT '统一社会信用代码',
    type VARCHAR(50) NOT NULL COMMENT '企业类型',
    address VARCHAR(500) COMMENT '地址',
    contact_name VARCHAR(50) COMMENT '联系人姓名',
    contact_phone VARCHAR(20) COMMENT '联系电话',
    license_no VARCHAR(100) COMMENT '营业执照编号',
    license_expiry DATE COMMENT '营业执照有效期',
    status VARCHAR(50) DEFAULT 'PENDING' COMMENT '企业状态',
    enterprise_code VARCHAR(10) COMMENT '企业代码',
    credit_score INT DEFAULT 80 COMMENT '信用评分',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted INT DEFAULT 0 COMMENT '逻辑删除',
    UNIQUE KEY uk_credit_code (unified_social_credit_code),
    KEY idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='企业信息表';

CREATE TABLE IF NOT EXISTS t_product_category (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    name VARCHAR(100) NOT NULL COMMENT '分类名称',
    parent_id BIGINT COMMENT '父分类ID',
    risk_level VARCHAR(20) DEFAULT 'LOW' COMMENT '风险等级',
    category_code VARCHAR(10) COMMENT '分类代码',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted INT DEFAULT 0 COMMENT '逻辑删除',
    KEY idx_parent_id (parent_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='产品分类表';

CREATE TABLE IF NOT EXISTS t_product (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    name VARCHAR(200) NOT NULL COMMENT '产品名称',
    category_id BIGINT NOT NULL COMMENT '分类ID',
    enterprise_id BIGINT NOT NULL COMMENT '企业ID',
    specification VARCHAR(200) COMMENT '规格',
    unit VARCHAR(20) COMMENT '单位',
    shelf_life_days INT COMMENT '保质期天数',
    storage_condition VARCHAR(200) COMMENT '存储条件',
    standard VARCHAR(100) COMMENT '执行标准编号',
    status INT DEFAULT 1 COMMENT '状态',
    product_code VARCHAR(10) COMMENT '产品代码',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted INT DEFAULT 0 COMMENT '逻辑删除',
    KEY idx_enterprise_id (enterprise_id),
    KEY idx_category_id (category_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='产品信息表';

CREATE TABLE IF NOT EXISTS t_production_batch (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    batch_no VARCHAR(50) NOT NULL COMMENT '批次号',
    product_id BIGINT NOT NULL COMMENT '产品ID',
    enterprise_id BIGINT NOT NULL COMMENT '企业ID',
    production_date DATE NOT NULL COMMENT '生产日期',
    expiry_date DATE COMMENT '保质期至',
    quantity INT COMMENT '数量',
    raw_materials JSON COMMENT '原料来源批次',
    production_line VARCHAR(100) COMMENT '生产线',
    quality_status VARCHAR(20) DEFAULT 'UNTESTED' COMMENT '质量状态',
    trace_code VARCHAR(20) NOT NULL COMMENT '溯源码',
    qr_code_url TEXT COMMENT '二维码URL',
    is_expired INT DEFAULT 0 COMMENT '是否已过期',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted INT DEFAULT 0 COMMENT '逻辑删除',
    UNIQUE KEY uk_trace_code (trace_code),
    KEY idx_batch_no (batch_no),
    KEY idx_enterprise_id (enterprise_id),
    KEY idx_product_id (product_id),
    KEY idx_expiry_date (expiry_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='生产批次表';

CREATE TABLE IF NOT EXISTS t_quality_inspection (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    batch_id BIGINT NOT NULL COMMENT '批次ID',
    inspector_id BIGINT COMMENT '检测员ID',
    inspection_type VARCHAR(50) COMMENT '检测类型',
    items JSON COMMENT '检测项目及结果',
    overall_result VARCHAR(20) COMMENT '总体判定结果',
    report_url VARCHAR(500) COMMENT '检测报告URL',
    inspected_at DATETIME COMMENT '检测时间',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted INT DEFAULT 0 COMMENT '逻辑删除',
    KEY idx_batch_id (batch_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='质检记录表';

CREATE TABLE IF NOT EXISTS t_supply_chain_record (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    batch_id BIGINT NOT NULL COMMENT '批次ID',
    from_enterprise_id BIGINT NOT NULL COMMENT '发货企业ID',
    to_enterprise_id BIGINT NOT NULL COMMENT '收货企业ID',
    transfer_type VARCHAR(50) COMMENT '转移类型',
    quantity INT COMMENT '数量',
    temperature DECIMAL(10,2) COMMENT '运输温度',
    transport_info JSON COMMENT '运输信息',
    received_at DATETIME COMMENT '收货时间',
    status VARCHAR(20) DEFAULT 'IN_TRANSIT' COMMENT '状态',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted INT DEFAULT 0 COMMENT '逻辑删除',
    KEY idx_batch_id (batch_id),
    KEY idx_from_enterprise_id (from_enterprise_id),
    KEY idx_to_enterprise_id (to_enterprise_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='供应链记录表';

CREATE TABLE IF NOT EXISTS t_trace_query_log (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    trace_code VARCHAR(20) NOT NULL COMMENT '溯源码',
    query_ip VARCHAR(50) COMMENT '查询IP',
    query_location VARCHAR(100) COMMENT '查询地点',
    query_device VARCHAR(50) COMMENT '查询设备',
    queried_at DATETIME COMMENT '查询时间',
    is_abnormal INT DEFAULT 0 COMMENT '是否异常查询',
    abnormal_reason VARCHAR(200) COMMENT '异常原因',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted INT DEFAULT 0 COMMENT '逻辑删除',
    KEY idx_trace_code (trace_code),
    KEY idx_queried_at (queried_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='溯源查询日志表';

INSERT INTO t_product_category (id, name, parent_id, risk_level, category_code) VALUES
(1, '生鲜食品', 0, 'HIGH', 'FRST'),
(2, '蔬菜水果', 1, 'HIGH', 'VEGF'),
(3, '肉类禽蛋', 1, 'HIGH', 'MEAT'),
(4, '水产品', 1, 'HIGH', 'FISH'),
(5, '加工食品', 0, 'MEDIUM', 'PROD'),
(6, '方便食品', 5, 'MEDIUM', 'INST'),
(7, '粮油调料', 0, 'LOW', 'GRAI'),
(8, '饮料酒水', 0, 'MEDIUM', 'BEVR');
