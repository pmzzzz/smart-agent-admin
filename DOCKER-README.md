# Docker 开发环境使用指南

本项目使用 Docker Compose 来管理开发环境的基础设施（MySQL 和 Redis），**无需修改任何代码**，应用仍然在本地运行。

## 📋 前置要求

- Docker Desktop（Mac/Windows）或 Docker Engine（Linux）
- Docker Compose（通常已包含在 Docker Desktop 中）
- Java 17+（用于运行后端应用）
- Node.js 18+（用于运行前端应用）

## 🚀 快速开始

### 1. 启动基础设施服务

```bash
# 在项目根目录执行
docker-compose up -d
```

这个命令会启动：
- MySQL 5.7（端口 3306）
- Redis 7（端口 6379）

### 2. 验证服务状态

```bash
# 查看容器状态
docker-compose ps

# 查看日志
docker-compose logs -f

# 查看 MySQL 日志
docker-compose logs -f mysql

# 查看 Redis 日志
docker-compose logs -f redis
```

### 3. 启动应用

**后端应用**（在本地运行）：
```bash
cd smart-admin-api-java17-springboot3/sa-admin
# 使用 IDE 运行 AdminApplication，或使用 Maven
mvn spring-boot:run
```

**前端应用**（在本地运行）：
```bash
cd smart-admin-web-javascript
npm install
npm run dev
```

## 🛠️ 常用命令

### 启动和停止

```bash
# 启动服务（后台运行）
docker-compose up -d

# 停止服务（保留数据）
docker-compose stop

# 停止并删除容器（保留数据）
docker-compose down

# 停止并删除容器和数据卷（⚠️ 会删除所有数据）
docker-compose down -v
```

### 查看日志

```bash
# 查看所有服务日志
docker-compose logs -f

# 查看特定服务日志
docker-compose logs -f mysql
docker-compose logs -f redis
```

### 进入容器

```bash
# 进入 MySQL 容器
docker-compose exec mysql bash

# 进入 Redis 容器
docker-compose exec redis sh

# 连接 MySQL（在容器内）
docker-compose exec mysql mysql -uroot -pSmartAdmin666 smart_admin_v3

# 连接 Redis（在容器内）
docker-compose exec redis redis-cli
```

### 数据管理

```bash
# 备份 MySQL 数据
docker-compose exec mysql mysqldump -uroot -pSmartAdmin666 smart_admin_v3 > backup.sql

# 恢复 MySQL 数据
docker-compose exec -T mysql mysql -uroot -pSmartAdmin666 smart_admin_v3 < backup.sql
```

## 🔧 配置说明

### 数据库配置

- **主机**: `127.0.0.1`（本地应用连接）
- **端口**: `3306`
- **数据库名**: `smart_admin_v3`
- **用户名**: `root`
- **密码**: `SmartAdmin666`

### Redis 配置

- **主机**: `127.0.0.1`（本地应用连接）
- **端口**: `6379`
- **密码**: 无

> ⚠️ **注意**: 由于应用在本地运行，连接地址使用 `127.0.0.1`，Docker 容器通过端口映射暴露服务，**无需修改任何代码**。

## 📁 数据持久化

数据存储在 Docker volumes 中，即使删除容器，数据也不会丢失：

- `mysql_data`: MySQL 数据文件
- `redis_data`: Redis 数据文件

## 🔄 重置环境

如果需要完全重置环境（删除所有数据）：

```bash
# 停止并删除所有容器和数据
docker-compose down -v

# 重新启动
docker-compose up -d
```

## ❓ 常见问题

### 1. 端口被占用

如果 3306 或 6379 端口已被占用，可以修改 `docker-compose.yml` 中的端口映射：

```yaml
ports:
  - "3307:3306"  # 将宿主机端口改为 3307
```

然后修改应用配置中的端口号。

### 2. MySQL 初始化失败

如果 SQL 脚本执行失败，可以手动执行：

```bash
# 进入容器
docker-compose exec mysql bash

# 连接 MySQL
mysql -uroot -pSmartAdmin666

# 执行 SQL 文件
source /docker-entrypoint-initdb.d/init.sql
```

### 3. 容器无法启动

检查端口占用和日志：

```bash
# 检查端口占用（Mac/Linux）
lsof -i :3306
lsof -i :6379

# 查看详细日志
docker-compose logs
```

## 📝 注意事项

1. **首次启动**: MySQL 容器首次启动时会自动执行 SQL 初始化脚本，可能需要几分钟时间
2. **数据安全**: 生产环境请修改默认密码
3. **性能**: 开发环境使用，如需更高性能可调整容器资源限制
4. **网络**: 所有服务在同一 Docker 网络中，可以通过服务名互相访问（但本地应用使用 127.0.0.1）

## 🎯 优势

✅ **环境隔离**: MySQL 和 Redis 在容器中运行，不影响本机环境  
✅ **零代码修改**: 应用配置无需改动，仍使用 127.0.0.1  
✅ **一键启动**: 一条命令启动所有基础设施  
✅ **数据持久化**: 数据存储在 volumes 中，安全可靠  
✅ **易于清理**: 可以随时删除容器和数据，重新开始

