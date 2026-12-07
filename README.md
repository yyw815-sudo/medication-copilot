# MedicationCopilot · 慢病用药智能伴诊助手

> 基于 **LangChain4j + RAG + Function Calling + WebFlux 流式输出** 的慢病用药问答与复诊随访助手。与 `MedicationReminderSystem`（慢性病智能用药提醒系统）形成"业务底座 + AI 助手"的双项目组合。

[![Java](https://img.shields.io/badge/Java-17-orange.svg)]() [![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.6-green.svg)]() [![LangChain4j](https://img.shields.io/badge/LangChain4j-1.0.0--beta3-blue.svg)]() [![Vue](https://img.shields.io/badge/Vue-3-42b883.svg)]() [![License](https://img.shields.io/badge/license-MIT-blue.svg)]()

---

## ✨ 核心能力

- **RAG 知识库问答**：药品说明书 / 诊疗指南文档向量化入 Pinecone，检索阈值 0.8，回答附带依据来源。
- **Function Calling 业务闭环**：大模型自主判断并调用「预约复诊 / 取消复诊 / 查询复诊号源」工具，直接读写 MySQL，而非只做问答。
- **多轮对话记忆隔离**：基于自定义 `ChatMemoryStore` 实现，MongoDB 持久化对话上下文（窗口 20 条），按 `memoryId` 隔离用户。
- **流式打字机效果**：WebFlux `Flux<String>` + SSE，前端实时渲染回答。
- **医疗安全约束**：System Prompt 强制追问过敏史 / 用药史、禁止编造预约结果、统一附加免责声明。

---

## 🏗️ 模块关系

```
前端 ChatPanel.vue (SSE 接收)
        │ POST /copilot/chat
        ▼
ChatController ──► MedicationAgent (AiService 接口)
                        │
        ┌───────────────┼────────────────┬─────────────────┐
        ▼               ▼                ▼                 ▼
 qwenStreaming    chatMemoryProvider  followUpTools  contentRetrieverPinecone
   (流式大模型)     (MongoDB 记忆)     (Function Calling)   (RAG 向量检索)
                                            │                   │
                                    FollowUpService       EmbeddingStore
                                            │                   │
                                         MySQL            Pinecone 向量库
```

---

## 📁 目录结构

```
MedicationCopilot/
├── backend/
│   ├── src/main/java/com/medication/copilot/
│   │   ├── MedicationCopilotApplication.java
│   │   ├── assistant/      # MedicationAgent 等 AiService 接口
│   │   ├── config/         # 记忆 / 向量检索 / Embedding 装配
│   │   ├── controller/     # ChatController 流式接口
│   │   ├── entity/ bean/   # FollowUp / ChatMessages / ChatForm
│   │   ├── mapper/ service/# MyBatis-Plus 业务链路
│   │   ├── store/          # MongoChatMemoryStore
│   │   └── tools/          # FollowUpTools / MedicalCalculatorTools
│   └── src/main/resources/ # application.properties / prompt 模板 / mapper XML
├── frontend/               # Vue3 + Vite 单页对话界面
├── docs/
│   ├── STRUCTURE_AND_MODULES.md
│   ├── REFACTOR_MAP.md
│   └── RESUME_POINTS.md
├── .env.example
└── LICENSE
```

---

## 🚀 快速开始

```bash
# 1. 配置密钥
cp .env.example .env   # 填入 DASHSCOPE_API_KEY / PINECONE_API_KEY / DB_PASSWORD

# 2. 后端
cd backend && mvn spring-boot:run

# 3. 前端
cd frontend && npm install && npm run dev
```

接口文档：`http://localhost:8080/doc.html`

> 本项目为开源项目二次开发版本，已按慢病用药场景完成命名、目录、业务语义与系统提示词改造。配置采用全新占位符文件，需自行填入密钥。

---

## ⚠️ 免责声明

本系统提供的用药与复诊建议仅供健康管理参考，不能替代专业医生的诊断与处方。
