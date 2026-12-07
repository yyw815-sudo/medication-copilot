package com.medication.copilot.assistant;
import dev.langchain4j.service.*;
import dev.langchain4j.service.spring.AiService;
import reactor.core.publisher.Flux;

import static dev.langchain4j.service.spring.AiServiceWiringMode.EXPLICIT;
@AiService(
    wiringMode = EXPLICIT,
    streamingChatModel = "qwenStreamingChatModel",
    chatMemoryProvider = "chatMemoryProvider",
    tools = "followUpTools",
    contentRetriever = "contentRetrieverPinecone" //配置向量存储
)
public interface MedicationAgent {
    @SystemMessage(fromResource = "medication-copilot-prompt.txt")
    Flux<String> chat(@MemoryId Long memoryId, @UserMessage String userMessage);
}
