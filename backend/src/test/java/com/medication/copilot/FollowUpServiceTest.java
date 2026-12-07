package com.medication.copilot;

import com.medication.copilot.entity.FollowUp;
import com.medication.copilot.service.FollowUpService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FollowUpServiceTest {
    @Autowired
    private FollowUpService followUpService;
    @Test
    void testGetOne() {
        FollowUp followUp = new FollowUp();
        followUp.setUsername("张三");
        followUp.setIdCard("123456789012345678");
        followUp.setDepartment("内科");
        followUp.setDate("2025-04-14");
        followUp.setTime("上午");
        FollowUp followUpDB = followUpService.getOne(followUp);
        System.out.println(followUpDB);
    }


    @Test
    void testSave() {
        FollowUp followUp = new FollowUp();
        followUp.setUsername("张三");
        followUp.setIdCard("123456789012345678");
        followUp.setDepartment("内科");
        followUp.setDate("2025-04-14");
        followUp.setTime("上午");
        followUp.setDoctorName("张医生");
        followUpService.save(followUp);
    }

    @Test
    void testRemoveById() {
        followUpService.removeById(1L);
    }
}

