package com.medication.copilot.service.impl;

import com.medication.copilot.entity.FollowUp;
import com.medication.copilot.mapper.FollowUpMapper;
import com.medication.copilot.service.FollowUpService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class FollowUpServiceImpl extends ServiceImpl<FollowUpMapper, FollowUp> implements FollowUpService {
    /**
    * 查询订单是否存在
    * @param followUp
    * @return
    */
    @Override
    public FollowUp getOne(FollowUp followUp) {
        LambdaQueryWrapper<FollowUp> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(FollowUp::getUsername, followUp.getUsername());
        queryWrapper.eq(FollowUp::getIdCard, followUp.getIdCard());
        queryWrapper.eq(FollowUp::getDepartment, followUp.getDepartment());
        queryWrapper.eq(FollowUp::getDate, followUp.getDate());
        queryWrapper.eq(FollowUp::getTime, followUp.getTime());
        FollowUp followUpDB = baseMapper.selectOne(queryWrapper);
        return followUpDB;
    }
}