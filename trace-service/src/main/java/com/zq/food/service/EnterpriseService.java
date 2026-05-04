package com.zq.food.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zq.food.common.exception.BusinessException;
import com.zq.food.common.result.ResultCode;
import com.zq.food.dao.mapper.EnterpriseMapper;
import com.zq.food.entity.Enterprise;
import com.zq.food.entity.dto.EnterpriseRegisterDTO;
import com.zq.food.entity.dto.EnterpriseReviewDTO;
import com.zq.food.entity.enums.EnterpriseStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Slf4j
@Service
@RequiredArgsConstructor
public class EnterpriseService extends ServiceImpl<EnterpriseMapper, Enterprise> {

    private final Random random = new Random();

    @Transactional(rollbackFor = Exception.class)
    public Enterprise register(EnterpriseRegisterDTO dto) {
        Optional<Enterprise> existing = this.lambdaQuery()
                .eq(Enterprise::getUnifiedSocialCreditCode, dto.getUnifiedSocialCreditCode())
                .oneOpt();
        if (existing.isPresent()) {
            throw new BusinessException(ResultCode.ENTERPRISE_ALREADY_EXIST);
        }

        Enterprise enterprise = new Enterprise();
        BeanUtils.copyProperties(dto, enterprise);
        enterprise.setStatus(EnterpriseStatus.PENDING);
        enterprise.setEnterpriseCode(generateEnterpriseCode());
        enterprise.setCreditScore(80);

        this.save(enterprise);
        log.info("企业注册成功: {}", enterprise.getName());
        return enterprise;
    }

    @Transactional(rollbackFor = Exception.class)
    public Enterprise review(Long id, EnterpriseReviewDTO dto) {
        Enterprise enterprise = this.getById(id);
        if (enterprise == null) {
            throw new BusinessException(ResultCode.ENTERPRISE_NOT_EXIST);
        }

        enterprise.setStatus(dto.getStatus());
        this.updateById(enterprise);
        log.info("企业审核完成: {}, 状态: {}", enterprise.getName(), dto.getStatus());
        return enterprise;
    }

    public Enterprise getApprovedEnterprise(Long id) {
        Enterprise enterprise = this.getById(id);
        if (enterprise == null) {
            throw new BusinessException(ResultCode.ENTERPRISE_NOT_EXIST);
        }
        if (!EnterpriseStatus.APPROVED.equals(enterprise.getStatus())) {
            throw new BusinessException(ResultCode.ENTERPRISE_NOT_APPROVED);
        }
        return enterprise;
    }

    public Page<Enterprise> page(Integer current, Integer size, String name, EnterpriseStatus status) {
        LambdaQueryWrapper<Enterprise> wrapper = new LambdaQueryWrapper<>();
        if (name != null && !name.isEmpty()) {
            wrapper.like(Enterprise::getName, name);
        }
        if (status != null) {
            wrapper.eq(Enterprise::getStatus, status);
        }
        wrapper.orderByDesc(Enterprise::getCreatedAt);
        return this.page(new Page<>(current, size), wrapper);
    }

    private String generateEnterpriseCode() {
        StringBuilder sb = new StringBuilder(4);
        for (int i = 0; i < 4; i++) {
            sb.append((char) ('A' + random.nextInt(26)));
        }
        return sb.toString();
    }
}
