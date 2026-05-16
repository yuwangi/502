# 智能翻译助手 | AI Translation Assistant

一个基于大语言模型的多语言翻译 Web 应用，支持自定义 LLM 配置和提示词模板。

## ✨ 功能特性

- 🌍 **多语言翻译**: 支持 11 种语言互译（中英日韩法德西俄阿葡及繁体中文）
- 🤖 **LLM 驱动**: 使用大语言模型提供高质量翻译
- ⚙️ **灵活配置**: 支持自定义 LLM API 端点、密钥和参数
- 📝 **提示词自定义**: 可自定义系统提示词和用户提示词模板
- 📜 **翻译历史**: 自动保存翻译记录，支持查看和管理
- 💾 **本地存储**: 配置和历史记录保存在本地文件
- 🐳 **Docker 部署**: 支持一键 Docker Compose 启动
- 🎨 **现代 UI**: 采用暗色主题和玻璃拟态设计风格

## 🛠 技术栈

### 后端
- **Spring Boot 3.2.1** - Java 应用框架
- **Java 17** - 编程语言
- **OkHttp** - HTTP 客户端（调用 LLM API）
- **Jackson** - JSON 处理
- **Maven** - 构建工具

### 前端
- **Vue 3** - 前端框架
- **Vite** - 构建工具
- **Vue Router** - 路由管理
- **Pinia** - 状态管理
- **Element Plus** - UI 组件库
- **Axios** - HTTP 客户端

### 部署
- **Docker** - 容器化
- **Docker Compose** - 服务编排
- **Nginx** - 前端 Web 服务器

## 🚀 快速开始

### 前置要求

- Docker 20.10+
- Docker Compose 2.0+

### 一键启动

```bash
# 克隆项目（或解压到目录）
cd /path/to/project

# 启动所有服务
docker-compose up --build

# 后台运行
docker-compose up -d --build
```

### 访问应用

- **前端页面**: http://localhost:3000
- **后端 API**: http://localhost:8080

### 停止服务

```bash
# 停止服务
docker-compose down

# 停止服务并删除数据卷
docker-compose down -v
```

## 📖 使用说明

### 1. 配置 LLM

首次使用需要配置 LLM 连接参数：

1. 访问 http://localhost:3000/config/llm
2. 填写以下信息：
   - **API 端点**: 如 `https://api.ywzxkj.com/v1/chat/completions`
   - **API 密钥**: 你的 API Key  如 `sk-IdMtusB1laSIKy6RGqtzh8QRmW7EMlbXFif19rqpTTBjzWPF`
   - **模型名称**: 如 `gpt-3.5-turbo`
   - **温度**: 建议 0.3（更确定）到 1.0（更随机）
3. 点击「保存配置」

**支持的 LLM 提供商**:
- OpenAI (ChatGPT)
- Azure OpenAI
- 任何兼容 OpenAI API 格式的本地模型或第三方服务

### 2. 自定义提示词（可选）

访问 http://localhost:3000/config/prompts 可以自定义翻译提示词：

- **系统提示词**: 定义翻译助手的角色和行为
- **用户提示词模板**: 使用 `{sourceLanguage}`, `{targetLanguage}`, `{text}` 变量

### 3. 开始翻译

1. 访问 http://localhost:3000
2. 选择源语言和目标语言
3. 输入要翻译的文本
4. 点击「开始翻译」
5. 查看翻译结果

### 4. 查看历史

访问 http://localhost:3000/history 查看所有翻译记录。

## 📁 项目结构

```
.
├── backend/                    # Spring Boot 后端
│   ├── src/main/java/com/translation/
│   │   ├── config/             # 配置类
│   │   ├── controller/         # REST 控制器
│   │   ├── model/              # 数据模型
│   │   ├── service/            # 业务逻辑
│   │   └── exception/          # 异常处理
│   ├── src/main/resources/
│   │   └── application.yml     # 应用配置
│   ├── pom.xml                 # Maven 依赖
│   └── Dockerfile              # 后端 Docker 配置
│
├── frontend/                   # Vue 3 前端
│   ├── src/
│   │   ├── api/                # API 服务
│   │   ├── components/         # Vue 组件
│   │   ├── router/             # 路由配置
│   │   ├── styles/             # 全局样式
│   │   ├── utils/              # 工具函数
│   │   ├── views/              # 页面视图
│   │   ├── App.vue             # 根组件
│   │   └── main.js             # 入口文件
│   ├── index.html              # HTML 模板
│   ├── vite.config.js          # Vite 配置
│   ├── package.json            # NPM 依赖
│   ├── nginx.conf              # Nginx 配置
│   └── Dockerfile              # 前端 Docker 配置
│
├── data/                       # 数据存储目录（自动创建）
│   ├── config/                 # 配置文件
│   │   ├── llm-config.json     # LLM 配置
│   │   └── prompts.json        # 提示词模板
│   └── translations/           # 翻译历史
│       └── history.json        # 历史记录
│
├── docker-compose.yml          # Docker Compose 配置
└── README.md                   # 项目文档
```

## 🔧 本地开发

### 后端开发

```bash
cd backend

# 使用 Maven 运行
./mvnw spring-boot:run

# 或使用 IDE 运行 TranslationApplication.java
```

后端将在 http://localhost:8080 启动

### 前端开发

```bash
cd frontend

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

前端将在 http://localhost:5173 启动

## 🌐 API 文档

### LLM 配置

```http
# 获取配置
GET /api/config/llm

# 保存配置
POST /api/config/llm
Content-Type: application/json

{
  "apiEndpoint": "string",
  "apiKey": "string",
  "modelName": "string",
  "temperature": 0.3,
  "maxTokens": 2000,
  "topP": 1.0,
  "frequencyPenalty": 0.0,
  "presencePenalty": 0.0
}
```

### 提示词配置

```http
# 获取提示词模板
GET /api/config/prompts

# 保存提示词模板
POST /api/config/prompts
Content-Type: application/json

{
  "systemPrompt": "string",
  "userPromptTemplate": "string"
}
```

### 翻译

```http
# 执行翻译
POST /api/translate
Content-Type: application/json

{
  "sourceLanguage": "en",
  "targetLanguage": "zh",
  "text": "Hello, world!"
}

# 响应
{
  "translatedText": "你好，世界！",
  "sourceLanguage": "en",
  "targetLanguage": "zh",
  "originalText": "Hello, world!",
  "timestamp": 1705747200000
}
```

### 历史记录

```http
# 获取历史记录
GET /api/history

# 删除单条记录
DELETE /api/history/{id}

# 清空所有记录
DELETE /api/history
```

## 🎯 端口映射

- **前端**: 宿主机端口 3000 → 容器端口 80
- **后端**: 宿主机端口 8080 → 容器端口 8080
- **数据卷**: `./data` → `/app/data` (后端容器)

## 💡 故障排除

### 翻译失败

1. 检查 LLM 配置是否正确
2. 验证 API Key 是否有效
3. 确认 API 端点可访问
4. 查看后端日志: `docker-compose logs backend`

### 无法连接后端

1. 确认后端服务已启动: `docker-compose ps`
2. 检查端口是否被占用: `lsof -i :8080`
3. 重启服务: `docker-compose restart backend`

### 配置未保存

1. 检查 data 目录权限
2. 查看后端日志是否有错误
3. 确认 Docker 卷挂载正确

## 📝 许可证

MIT License

## 🤝 贡献

欢迎提交 Issue 和 Pull Request！

---

**Made with ❤️ using Spring Boot + Vue 3**