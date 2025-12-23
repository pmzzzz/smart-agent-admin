#!/bin/bash

# Smart Admin Docker 环境停止脚本

echo "🛑 停止 Smart Admin 开发环境..."

if command -v docker-compose > /dev/null 2>&1; then
    docker-compose stop
    echo "✅ 服务已停止（数据已保留）"
    echo ""
    echo "💡 提示："
    echo "   - 重新启动: docker-compose start 或 docker-compose up -d"
    echo "   - 删除容器: docker-compose down"
    echo "   - 删除数据: docker-compose down -v"
else
    docker compose stop
    echo "✅ 服务已停止（数据已保留）"
    echo ""
    echo "💡 提示："
    echo "   - 重新启动: docker compose start 或 docker compose up -d"
    echo "   - 删除容器: docker compose down"
    echo "   - 删除数据: docker compose down -v"
fi

