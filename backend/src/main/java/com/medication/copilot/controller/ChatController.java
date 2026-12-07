package com.medication.copilot.controller;

import com.medication.copilot.assistant.MedicationAgent;
import com.medication.copilot.bean.ChatForm;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@Tag(name = "慢病用药智能助手")
@RestController
@RequestMapping("/copilot")
public class ChatController {
    @Autowired
    private MedicationAgent copilotAgent;
    @Operation(summary = "对话")
    @PostMapping(value = "/chat", produces = "text/stream;charset=utf-8")
    public Flux<String> chat(@RequestBody ChatForm chatForm) {
        return copilotAgent.chat(chatForm.getMemoryId(), chatForm.getMessage());
    }
}
