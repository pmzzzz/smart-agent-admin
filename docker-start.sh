#!/bin/bash

# Smart Admin Docker 环境启动脚本

echo "🚀 启动 Smart Admin 开发环境..."

# 检查 Docker 是否运行
if ! docker info > /dev/null 2>&1; then
    echo "❌ Docker 未运行，请先启动 Docker Desktop"
    exit 1
fi

# 检查 Docker Compose
if ! command -v docker-compose > /dev/null 2>&1 && ! docker compose version > /dev/null 2>&1; then
    echo "❌ Docker Compose 未安装"
    exit 1
fi

# 启动服务
echo "📦 启动 MySQL 和 Redis 容器..."
if command -v docker-compose > /dev/null 2>&1; then
    docker-compose up -d
else
    docker compose up -d
fi

# 等待服务就绪
echo "⏳ 等待服务启动..."
sleep 5

# 检查服务状态
echo ""
echo "📊 服务状态："
if command -v docker-compose > /dev/null 2>&1; then
    docker-compose ps
else
    docker compose ps
fi

echo ""
echo "✅ 服务启动完成！"
echo ""
echo "📝 下一步："
echo "   1. 后端: 在 IDE 中运行 AdminApplication 或使用 mvn spring-boot:run"
echo "   2. 前端: cd smart-admin-web-javascript && npm run dev"
echo ""
echo "🔍 查看日志: docker-compose logs -f"
echo "🛑 停止服务: docker-compose stop"
echo "🗑️  删除服务: docker-compose down"

