# 智能翻译助手 - 单容器全栈部署
# 使用镜像加速：Docker Hub 官方镜像 + 国内 npm 镜像

# ==================== 阶段1：构建前端 ====================
FROM node:20-alpine AS frontend-build

WORKDIR /app/frontend

# 复制前端依赖文件并使用国内镜像加速
COPY repo/frontend/package*.json ./
RUN npm install --registry=https://registry.npmmirror.com

# 复制前端源代码并构建
COPY repo/frontend/ ./
RUN npm run build

# ==================== 阶段2：构建后端 ====================
FROM maven:3.9.6-eclipse-temurin-17 AS backend-build

WORKDIR /app/backend

# 复制 Maven 依赖文件并使用国内镜像加速
COPY repo/backend/pom.xml ./
RUN mvn dependency:go-offline -B -Dmaven.wagon.http.ssl.insecure=true -Dmaven.wagon.http.ssl.allowall=true

# 复制后端源代码并构建
COPY repo/backend/src ./src
RUN mvn clean package -DskipTests

# ==================== 阶段3：运行时环境 ====================
FROM eclipse-temurin:17-jdk

# 设置环境变量
ENV DEBIAN_FRONTEND=noninteractive \
    DATA_DIR=/app/data \
    BACKEND_PORT=8080 \
    FRONTEND_PORT=3000

# 安装必要的工具：nginx、supervisor、wget（用于健康检查）
RUN apt-get update && \
    apt-get install -y nginx supervisor wget && \
    rm -rf /var/lib/apt/lists/*

# 创建必要的目录
RUN mkdir -p /app/data/config /app/data/translations /app/backend /var/log/supervisor /run/nginx

# 复制后端 JAR 包
COPY --from=backend-build /app/backend/target/*.jar /app/backend/app.jar

# 复制前端构建产物
COPY --from=frontend-build /app/frontend/dist /usr/share/nginx/html

# 复制 nginx 配置
COPY repo/frontend/nginx.conf /etc/nginx/nginx.conf

# 修改 nginx 配置中的后端地址为 localhost，并移除 user nginx 配置
RUN sed -i 's/proxy_pass http:\/\/backend:8080\/api;/proxy_pass http:\/\/localhost:8080\/api;/g' /etc/nginx/nginx.conf && \
    sed -i 's/listen       80;/listen       3000;/g' /etc/nginx/nginx.conf && \
    sed -i 's/^user[[:space:]]\+nginx;$/user root;/g' /etc/nginx/nginx.conf

# 创建 supervisor 配置
RUN cat > /etc/supervisor/conf.d/supervisord.conf << 'EOF'
[supervisord]
nodaemon=true
user=root
logfile=/var/log/supervisor/supervisord.log
pidfile=/run/supervisord.pid

[program:backend]
command=java -jar /app/backend/app.jar
autostart=true
autorestart=true
priority=1
stdout_logfile=/var/log/supervisor/backend.log
stderr_logfile=/var/log/supervisor/backend-error.log
environment=DATA_DIR=/app/data

[program:nginx]
command=nginx -g 'daemon off;'
autostart=true
autorestart=true
priority=2
stdout_logfile=/var/log/supervisor/nginx.log
stderr_logfile=/var/log/supervisor/nginx-error.log
EOF

# 设置工作目录
WORKDIR /app

# 暴露端口（使用非标准端口）
EXPOSE 8080 3000

# 健康检查
HEALTHCHECK --interval=30s --timeout=10s --start-period=60s --retries=3 \
    CMD wget --quiet --tries=1 --spider http://localhost:8080/actuator/health || exit 1

# 启动 supervisor 管理所有服务
ENTRYPOINT ["/usr/bin/supervisord", "-c", "/etc/supervisor/conf.d/supervisord.conf"]
