# MedicationCopilot 改造映射表

> 原项目：Sakura050512/guiguXiaozhi（AI 伴诊助手，Java / LangChain4j）
> 改造目标：慢病用药智能伴诊助手，与 MedicationReminderSystem 组成医疗双项目

## 一、命名与结构映射

| 原名称 | 改造后 | 改造类型 |
|--------|--------|----------|
| `guiguXiaozhi_backend` | `backend` | 目录改名 |
| `guiguXiaozhi_frontend` | `frontend` | 目录改名 |
| `com.atguigu.java.ai.langchain4j` | `com.medication.copilot` | 包名重构 |
| `XiaozhiApp` | `MedicationCopilotApplication` | 类名重命名 |
| `XiaozhiAgent` | `MedicationAgent` | 类名重命名 |
| `XiaozhiController` | `ChatController` | 类名重命名 |
| `XiaozhiAgentConfig` | `MedicationAgentConfig` | 类名重命名 |
| `Appointment` / `AppointmentService` / `AppointmentMapper` | `FollowUp` / `FollowUpService` / `FollowUpMapper` | 业务实体语义重构 |
| `AppointmentTools` | `FollowUpTools` | 工具类重命名 |
| `CalculatorTools` | `MedicalCalculatorTools` | 工具类重命名 |
| `@Tool 预约挂号 / 取消预约挂号 / 查询是否有号源` | `预约复诊 / 取消复诊预约 / 查询复诊号源` | 业务语义重构 |
| `xhaozhi-prompt-template.txt` | `medication-copilot-prompt.txt` | 提示词重写 |
| `ChatWindow.vue` | `ChatPanel.vue` | 组件重命名 |
| `application.properties` | **全新编写**的占位符配置 | 配置重置（原文件未复制） |

## 二、业务语义改造

- 原场景：医院智能导诊 + 预约挂号。
- 新场景：**慢病患者复诊随访 + 用药咨询**。知识库从"医院信息/科室/神经内科"改为"药品说明书/慢病诊疗指南"，工具从"挂号"改为"复诊预约"，System Prompt 增加过敏史追问与医疗免责声明。

## 三、与本人原项目的关系

- `MedicationReminderSystem` 提供业务底座（用药计划、提醒、病历、家庭协作）；
- `MedicationCopilot` 作为 AI 层，可通过 Function Calling 调用前者的接口（当前版本已预留 `FollowUpTools` 工具链，后续可替换为真实用药计划查询接口）。

## 四、注意事项

- 配置中已使用 `${...}` 环境变量占位符，**不要**把真实 API Key 写进任何文件；
- 二次开发须保留原项目 LICENSE 与版权声明；
- 面试时如实说明"基于开源项目二次开发，完成了 XX 改造"，不要声称完全从零编写。
