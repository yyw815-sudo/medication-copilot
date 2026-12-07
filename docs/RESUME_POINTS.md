# MedicationCopilot 简历要点

## 项目名称
慢病用药智能伴诊助手（MedicationCopilot）｜ 核心开发

## 技术栈
Spring Boot 3.2、Java 17、LangChain4j 1.0.0-beta3、WebFlux（SSE 流式输出）、RAG、Function Calling、MongoDB、MySQL、MyBatis-Plus、Pinecone 向量库、Vue 3

## 职责与亮点（按 STAR 组织）

1. **RAG 知识库问答**：基于 LangChain4j 构建药品说明书 / 慢病诊疗指南知识库，通过 Embedding 模型向量化入 Pinecone，配置相似度阈值 0.8 与召回策略，实现带依据来源的用药问答。
2. **Function Calling 业务闭环**：设计 `@Tool` 工具链（复诊预约、取消、号源查询），让大模型自主判断意图并调用 MySQL 业务接口，配合重复预约校验，实现"对话即业务操作"的闭环。
3. **多轮对话记忆隔离**：实现 `ChatMemoryStore` 接口，用 MongoDB 持久化 20 条窗口消息，按 `memoryId` 完成用户级上下文隔离，解决多用户对话串话问题。
4. **流式交互与工程化**：使用 WebFlux `Flux<String>` + SSE 实现打字机式回答；通过 `@AiService` 显式装配大模型、记忆、工具、检索四个 Bean，配置全部环境变量化。

## 成果量化写法建议
- 对话接口流式首字响应 <1s（请自行压测后填入真实数据）；
- 知识库召回阈值 0.8，覆盖 N 份药品说明书（填入真实数量）；
- 3 个业务工具完成复诊预约全流程闭环。

> ⚠️ 数字必须来自你自己的真实测试，不要在简历里写没有验证过的指标。
