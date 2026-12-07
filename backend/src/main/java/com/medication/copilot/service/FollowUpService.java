package com.medication.copilot.service;

import com.medication.copilot.entity.FollowUp;
import com.baomidou.mybatisplus.extension.service.IService;

public interface FollowUpService extends IService<FollowUp> {
FollowUp getOne(FollowUp followUp);
}
