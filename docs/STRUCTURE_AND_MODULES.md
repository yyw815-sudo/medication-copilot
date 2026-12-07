# MedicationCopilot 代码结构与模块关系

## 一、代码结构（改造后）

| 模块 | 关键类 | 职责 |
|------|--------|------|
| `assistant/` | `MedicationAgent`、`Assistant`、`MemoryChatAssistant`、`SeparateChatAssistant` | LangChain4j `AiService` 声明式接口，把大模型、记忆、工具、向量检索四者装配成一个 Agent |
| `config/` | `MedicationAgentConfig`、`EmbeddingStoreConfig`、`MemoryChatAssistantConfig`、`SeparateChatAssistantConfig` | 装配 `ChatMemoryProvider`（窗口 20 条）、`ContentRetriever`（Pinecone，阈值 0.8）、Embedding 模型 |
| `controller/` | `ChatController` | `POST /copilot/chat`，返回 `Flux<String>` 流式响应 |
| `tools/` | `FollowUpTools`、`MedicalCalculatorTools` | `@Tool` 标注的 Function Calling：预约复诊、取消复诊、查询复诊号源；计算类工具 |
| `entity/ bean/ mapper/ service/` | `FollowUp`、`ChatMessages`、`ChatForm`、`FollowUpMapper`、`FollowUpService` | MySQL 业务链路（MyBatis-Plus），单表 CRUD + 重复预约校验 |
| `store/` | `MongoChatMemoryStore` | 实现 `ChatMemoryStore`，按 `memoryId` 在 MongoDB 读写/删除对话消息 |
| `resources/` | `medication-copilot-prompt.txt`、`mapper/FollowUpMapper.xml` | System Prompt 与 SQL 映射 |
| `frontend/src/components/` | `ChatPanel.vue` | SSE 流式接收、消息气泡渲染、会话管理 |

## 二、模块关系（调用链）

1. **请求入口**：前端 `ChatPanel.vue` → `POST /copilot/chat`（携带 `memoryId` + `message`）。
2. **Agent 编排**：`ChatController` 调用 `MedicationAgent.chat()`。该类通过 `@AiService` 显式绑定四个 Bean：
   - `qwenStreamingChatModel`：流式大模型；
   - `chatMemoryProvider`：从 MongoDB 加载历史 20 条消息；
   - `followUpTools`：暴露给大模型可调用的业务工具；
   - `contentRetrieverPinecone`：从向量库检索知识片段。
3. **工具执行**：大模型判断意图 → 触发 `FollowUpTools` → `FollowUpService` → MySQL，实现"查询号源 → 用户确认 → 写入复诊记录"的闭环。
4. **知识增强**：`EmbeddingStoreConfig` 负责文档向量化入库；`contentRetrieverPinecone` 按相似度 ≥0.8 召回片段注入 Prompt。
5. **记忆持久化**：`MongoChatMemoryStore` 用 `ChatMessageSerializer` 序列化消息，按 `memoryId` upsert，实现用户间上下文隔离。

## 三、核心功能清单

- 流式对话（打字机效果）
- 慢病用药 RAG 问答（带来源约束）
- Function Calling：复诊预约 / 取消 / 号源查询
- 多轮对话记忆与用户隔离
- 防重复预约（按科室 + 时间校验）
- Swagger/Knife4j 接口文档

## 四、可复用价值

- `MedicationAgent` 的声明式装配方式可直接迁移到任何其他业务 Agent；
- `MongoChatMemoryStore` 是通用的会话隔离组件；
- `FollowUpTools` 展示了"大模型调用真实业务接口"的完整范式，比单纯问答更有工程说服力。
