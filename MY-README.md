# SmartAdmin 开发指南

本指南将详细介绍如何配置环境、启动项目以及进行进一步开发。

---

## 📋 目录

- [环境要求](#环境要求)
- [一、Docker 环境配置](#一docker-环境配置)
- [二、项目启动](#二项目启动)
- [三、项目结构说明](#三项目结构说明)
- [四、开发规范](#四开发规范)
- [五、常见开发场景](#五常见开发场景)
- [六、代码生成器使用](#六代码生成器使用)
- [七、常见问题](#七常见问题)

---

## 环境要求

### 必需环境

| 环境 | 版本要求 | 说明 |
|------|---------|------|
| **Java** | 17+ | 本项目使用 Java 17 + SpringBoot 3 |
| **Node.js** | 18+ | 前端开发需要 |
| **Maven** | 3.6+ | Java 项目构建工具 |
| **Docker** | 最新版 | 用于运行 MySQL 和 Redis |
| **Docker Compose** | 最新版 | 通常包含在 Docker Desktop 中 |

### 可选工具

- **IDE**：IntelliJ IDEA（推荐）或 Eclipse
- **数据库客户端**：Navicat、DBeaver、DataGrip 等
- **API 测试**：Postman、Apifox 等

---

## 一、Docker 环境配置

### 1.1 安装 Docker

#### macOS
```bash
# 下载并安装 Docker Desktop for Mac
# https://www.docker.com/products/docker-desktop
```

#### Windows
```bash
# 下载并安装 Docker Desktop for Windows
# https://www.docker.com/products/docker-desktop
```

#### Linux
```bash
# Ubuntu/Debian
curl -fsSL https://get.docker.com -o get-docker.sh
sudo sh get-docker.sh

# 启动 Docker 服务
sudo systemctl start docker
sudo systemctl enable docker
```

### 1.2 验证 Docker 安装

```bash
# 检查 Docker 版本
docker --version

# 检查 Docker Compose 版本
docker-compose --version
# 或者
docker compose version
```

### 1.3 启动基础设施服务

项目使用 Docker Compose 管理 MySQL 和 Redis，**应用代码在本地运行**，只有数据库服务在容器中运行。

#### 方式一：使用脚本（推荐）

```bash
# 启动服务
./docker-start.sh

# 停止服务
./docker-stop.sh
```

#### 方式二：使用 Docker Compose 命令

```bash
# 在项目根目录执行
docker-compose up -d
```

这个命令会启动：
- **MySQL 5.7**（端口 3306）
- **Redis 7**（端口 6379）

### 1.4 验证服务状态

```bash
# 查看容器运行状态
docker-compose ps

# 应该看到两个容器都在运行（Status: Up）
# smart-admin-mysql    Up (healthy)
# smart-admin-redis    Up (healthy)
```

### 1.5 检查服务日志

```bash
# 查看所有服务日志
docker-compose logs -f

# 查看 MySQL 日志
docker-compose logs -f mysql

# 查看 Redis 日志
docker-compose logs -f redis
```

### 1.6 数据库配置信息

| 配置项 | 值 | 说明 |
|--------|-----|------|
| **MySQL 主机** | `127.0.0.1` | 本地应用连接地址 |
| **MySQL 端口** | `3306` | 默认端口 |
| **数据库名** | `smart_admin_v3` | 数据库名称 |
| **用户名** | `root` | 数据库用户名 |
| **密码** | `Zhuoda#123` | 数据库密码 |
| **Redis 主机** | `127.0.0.1` | 本地应用连接地址 |
| **Redis 端口** | `6379` | 默认端口 |
| **Redis 密码** | 无 | 开发环境未设置密码 |

> 💡 **注意**：首次启动时，MySQL 容器会自动执行 SQL 初始化脚本（`数据库SQL脚本/mysql/smart_admin_v3.sql`），可能需要几分钟时间，请耐心等待。

### 1.7 常用 Docker 命令

```bash
# 启动服务（后台运行）
docker-compose up -d

# 停止服务（保留数据）
docker-compose stop

# 停止并删除容器（保留数据）
docker-compose down

# 停止并删除容器和数据卷（⚠️ 会删除所有数据）
docker-compose down -v

# 重启服务
docker-compose restart

# 进入 MySQL 容器
docker-compose exec mysql bash

# 连接 MySQL（在容器内）
docker-compose exec mysql mysql -uroot -p'Zhuoda#123' smart_admin_v3

# 连接 Redis（在容器内）
docker-compose exec redis redis-cli

# 备份 MySQL 数据
docker-compose exec mysql mysqldump -uroot -p'Zhuoda#123' smart_admin_v3 > backup.sql

# 恢复 MySQL 数据
docker-compose exec -T mysql mysql -uroot -p'Zhuoda#123' smart_admin_v3 < backup.sql
```

---

## 二、项目启动

### 2.1 后端启动

#### 方式一：使用 IDE（推荐）

1. **导入项目**
   - 打开 IntelliJ IDEA
   - `File` → `Open` → 选择 `smart-admin-api-java17-springboot3` 目录

2. **配置 JDK**
   - `File` → `Project Structure` → `Project`
   - 设置 `SDK` 为 Java 17
   - 设置 `Language level` 为 17

3. **Maven 配置**
   - IDEA 会自动识别 Maven 项目
   - 等待 Maven 依赖下载完成（首次可能需要较长时间）

4. **启动应用**
   - 找到 `sa-admin` 模块下的 `AdminApplication` 类
   - 右键 → `Run 'AdminApplication'`
   - 或者点击类旁边的绿色运行按钮

5. **验证启动**
   - 访问：http://localhost:1024/swagger-ui/index.html
   - 能看到 Swagger API 文档页面
   - 账号：`api`，密码：`1024`

#### 方式二：使用 Maven 命令

```bash
# 进入后端项目目录
cd smart-admin-api-java17-springboot3/sa-admin

# 启动应用
mvn spring-boot:run
```

#### 后端配置说明

**配置文件位置**：
- `sa-admin/src/main/resources/dev/application.yaml` - 应用配置
- `sa-base/src/main/resources/dev/sa-base.yaml` - 基础配置（数据库、Redis 等）

**关键配置**：
```yaml
# 数据库配置（已配置好，一般无需修改）
spring:
  datasource:
    url: jdbc:p6spy:mysql://127.0.0.1:3306/smart_admin_v3?...
    username: root
    password: Zhuoda#123

# Redis 配置（已配置好，一般无需修改）
  data:
    redis:
      host: 127.0.0.1
      port: 6379
      password:

# 服务端口
server:
  port: 1024

# 日志目录（macOS 兼容）
project:
  log-directory: ${user.home}/logs/smart_admin_v3/${project.name}/${spring.profiles.active}
```

### 2.2 前端启动

#### 选择前端版本

项目提供两个前端版本：
- **JavaScript 版本**：`smart-admin-web-javascript`（推荐，简单易用）
- **TypeScript 版本**：`smart-admin-web-typescript`

#### 启动 JavaScript 版本

```bash
# 进入前端项目目录
cd smart-admin-web-javascript

# 安装依赖（首次需要）
npm install

# 启动开发服务器
npm run dev
```

#### 启动 TypeScript 版本

```bash
# 进入前端项目目录
cd smart-admin-web-typescript

# 安装依赖（首次需要）
npm install

# 启动开发服务器
npm run dev
```

#### 访问前端

- **开发地址**：http://localhost:8080
- **默认账号**：`admin`
- **默认密码**：`123456`

### 2.3 移动端启动（可选）

```bash
# 进入移动端项目目录
cd smart-app

# 安装依赖
npm install

# 启动 H5 开发环境
npm run dev:h5

# 访问地址：http://localhost:8080
```

---

## 三、项目结构说明

### 3.1 整体目录结构

```
smart-admin/
├── smart-admin-api-java17-springboot3/    # 后端项目（Java 17）
│   ├── sa-base/                           # 基础模块（通用功能）
│   └── sa-admin/                          # 管理后台模块
├── smart-admin-web-javascript/            # 前端项目（JavaScript）
├── smart-admin-web-typescript/            # 前端项目（TypeScript）
├── smart-app/                             # 移动端项目（UniApp）
├── 数据库SQL脚本/                         # 数据库初始化脚本
├── docker-compose.yml                     # Docker Compose 配置
└── README.md                              # 项目说明
```

### 3.2 后端项目结构

#### sa-base（基础模块）

```
sa-base/
└── src/main/java/net/lab1024/sa/base/
    ├── common/                            # 公共类
    │   ├── code/                          # 错误码定义
    │   ├── domain/                        # 通用领域对象
    │   ├── enumeration/                   # 枚举类
    │   ├── util/                          # 工具类
    │   └── ...
    ├── config/                            # 配置类
    ├── handler/                           # 全局处理器
    ├── module/
    │   └── support/                       # 支撑功能模块
    │       ├── captcha/                   # 验证码
    │       ├── config/                    # 系统配置
    │       ├── dict/                      # 数据字典
    │       ├── file/                      # 文件管理
    │       ├── codegenerator/             # 代码生成器
    │       └── ...
    └── listener/                          # 监听器
```

#### sa-admin（管理后台模块）

```
sa-admin/
└── src/main/java/net/lab1024/sa/admin/
    ├── module/
    │   ├── system/                        # 系统功能模块
    │   │   ├── department/                # 部门管理
    │   │   ├── employee/                  # 员工管理
    │   │   ├── role/                      # 角色管理
    │   │   ├── menu/                      # 菜单管理
    │   │   └── ...
    │   └── business/                      # 业务功能模块
    │       ├── oa/                        # OA 办公
    │       │   ├── notice/                # 通知公告
    │       │   ├── enterprise/            # 企业信息
    │   │       └── ...
    │       └── ...
    └── config/                            # 管理后台特有配置
```

### 3.3 后端四层架构

项目采用**四层架构**设计，每层职责清晰：

```
Controller（控制层）
    ↓
Service（服务层）
    ↓
Manager（管理器层）
    ↓
Dao（数据访问层）
```

**各层职责**：

1. **Controller 层**
   - 处理 HTTP 请求
   - 参数校验
   - 返回响应

2. **Service 层**
   - 业务逻辑处理
   - 事务管理
   - 调用 Manager 层

3. **Manager 层**
   - 数据访问封装
   - 复杂的数据库操作
   - 继承 `ServiceImpl<Dao, Entity>`

4. **Dao 层**
   - MyBatis Mapper 接口
   - SQL 映射

**示例代码结构**：

```
department/
├── controller/
│   └── DepartmentController.java         # 控制器
├── service/
│   └── DepartmentService.java            # 服务层
├── manager/
│   └── DepartmentCacheManager.java       # 管理器层
├── dao/
│   └── DepartmentDao.java                # 数据访问层
└── domain/
    ├── entity/
    │   └── DepartmentEntity.java         # 实体类
    ├── form/
    │   ├── DepartmentAddForm.java        # 添加表单
    │   └── DepartmentUpdateForm.java     # 更新表单
    └── vo/
        └── DepartmentVO.java             # 视图对象
```

### 3.4 前端项目结构

```
smart-admin-web-javascript/
└── src/
    ├── api/                               # API 接口定义
    │   ├── system/                        # 系统模块 API
    │   ├── business/                      # 业务模块 API
    │   └── support/                       # 支撑模块 API
    ├── components/                        # 组件
    │   ├── framework/                     # 框架组件
    │   ├── system/                        # 系统组件
    │   └── business/                      # 业务组件
    ├── constants/                         # 常量定义
    ├── views/                             # 页面视图
    │   ├── system/                        # 系统页面
    │   ├── business/                      # 业务页面
    │   └── support/                       # 支撑页面
    ├── router/                            # 路由配置
    ├── store/                             # 状态管理
    ├── utils/                             # 工具函数
    └── layout/                            # 布局组件
```

---

## 四、开发规范

### 4.1 三个重要单词

项目中定义了三个重要的模块分类：

| 单词 | 说明 | 位置 | 举例 |
|------|------|------|------|
| **support** | 支撑功能 | `sa-base/module/support` | 文件、字典、配置等 |
| **system** | 系统功能 | `sa-admin/module/system` | 员工、部门、角色、权限等 |
| **business** | 业务功能 | `sa-admin/module/business` | 具体的业务需求 |

### 4.2 命名规范

#### 后端命名

- **Controller**：`XxxController`
- **Service**：`XxxService`
- **Manager**：`XxxManager` 或 `XxxCacheManager`
- **Dao**：`XxxDao`
- **Entity**：`XxxEntity`
- **Form**：`XxxAddForm`、`XxxUpdateForm`、`XxxQueryForm`
- **VO**：`XxxVO`

#### 前端命名

- **API 文件**：`xxx-api.js` 或 `xxx-api.ts`
- **常量文件**：`xxx-const.js` 或 `xxx-const.ts`
- **页面组件**：`XxxList.vue`、`XxxForm.vue`

### 4.3 代码规范

#### 后端规范

1. **统一使用 ResponseDTO 返回**
   ```java
   public ResponseDTO<XxxVO> getById(Long id) {
       return ResponseDTO.ok(xxxService.getById(id));
   }
   ```

2. **使用 @Valid 进行参数校验**
   ```java
   public ResponseDTO<String> add(@RequestBody @Valid XxxAddForm addForm) {
       return xxxService.add(addForm);
   }
   ```

3. **使用 @SaCheckPermission 进行权限控制**
   ```java
   @SaCheckPermission("xxx:add")
   public ResponseDTO<String> add(@RequestBody @Valid XxxAddForm addForm) {
       // ...
   }
   ```

4. **使用 Swagger 注解**
   ```java
   @Operation(summary = "添加")
   @Tag(name = "XXX管理")
   ```

#### 前端规范

1. **使用枚举常量，避免魔法数字**
   ```javascript
   // ✅ 推荐
   import { GoodsStatusEnum } from '@/constants/business/goods-const';
   if (status === GoodsStatusEnum.ON_SALE.value) {
       // ...
   }
   
   // ❌ 不推荐
   if (status === 1) {
       // ...
   }
   ```

2. **统一的 API 调用方式**
   ```javascript
   import { goodsApi } from '@/api/business/goods-api';
   
   const result = await goodsApi.queryPage(queryForm);
   if (result.data) {
       // 处理数据
   }
   ```

---

## 五、常见开发场景

### 5.1 添加新的业务功能模块

#### 步骤一：创建数据库表

```sql
CREATE TABLE `t_xxx` (
  `xxx_id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `xxx_name` varchar(255) NOT NULL COMMENT '名称',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`xxx_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='XXX表';
```

#### 步骤二：使用代码生成器

1. 启动后端项目
2. 访问：http://localhost:1024/swagger-ui/index.html
3. 找到 `CodeGeneratorController` → `查询表列表`
4. 选择刚创建的表，配置生成参数
5. 预览代码，确认无误后下载
6. 将生成的代码放入对应目录

#### 步骤三：手动创建（如果不用代码生成器）

按照四层架构创建文件：

```
module/business/xxx/
├── controller/XxxController.java
├── service/XxxService.java
├── manager/XxxManager.java
├── dao/XxxDao.java
└── domain/
    ├── entity/XxxEntity.java
    ├── form/
    │   ├── XxxAddForm.java
    │   ├── XxxUpdateForm.java
    │   └── XxxQueryForm.java
    └── vo/XxxVO.java
```

#### 步骤四：配置菜单和权限

1. 登录管理后台
2. 进入 `系统管理` → `菜单管理`
3. 添加菜单（设置路由、权限标识等）
4. 为角色分配权限

#### 步骤五：创建前端页面

```javascript
// views/business/xxx/XxxList.vue
<template>
  <div>
    <!-- 列表页面 -->
  </div>
</template>

<script setup>
import { xxxApi } from '@/api/business/xxx-api';

// 页面逻辑
</script>
```

### 5.2 修改现有功能

1. **定位代码位置**
   - 后端：根据功能模块找到对应的 Controller
   - 前端：根据路由找到对应的 Vue 文件

2. **修改代码**
   - 遵循现有代码风格
   - 保持命名规范

3. **测试验证**
   - 本地测试功能是否正常
   - 检查是否有权限问题

### 5.3 添加新的 API 接口

#### 后端

```java
@RestController
@Tag(name = "XXX管理")
public class XxxController {
    
    @Resource
    private XxxService xxxService;
    
    @Operation(summary = "查询详情")
    @PostMapping("/xxx/getById")
    @SaCheckPermission("xxx:query")
    public ResponseDTO<XxxVO> getById(@RequestBody @Valid XxxQueryForm queryForm) {
        return ResponseDTO.ok(xxxService.getById(queryForm.getId()));
    }
}
```

#### 前端

```javascript
// api/business/xxx-api.js
import { getRequest } from '@/lib/axios';

export const xxxApi = {
    // 查询详情
    getById: (id) => {
        return getRequest('/xxx/getById', { id });
    },
};
```

### 5.4 使用数据字典

```java
// 后端：Entity 中使用
@DictValue(type = DictTypeConst.XXX_TYPE)
private Integer type;
```

```javascript
// 前端：使用字典插件
import { useDict } from '@/plugins/dict-plugin';

const { getDictOptions } = useDict();
const typeOptions = getDictOptions('xxx_type');
```

---

## 六、代码生成器使用

### 6.1 访问代码生成器

1. 启动后端项目
2. 访问：http://localhost:1024/swagger-ui/index.html
3. 找到 `CodeGeneratorController`

### 6.2 生成代码步骤

1. **查询表列表**
   - 调用 `查询表列表` 接口
   - 选择要生成代码的表

2. **配置代码生成参数**
   - 设置包名、作者等信息
   - 选择要生成的代码类型（Controller、Service、Manager、Dao、前端页面等）

3. **预览代码**
   - 预览生成的代码
   - 确认代码是否符合要求

4. **下载代码**
   - 确认无误后下载
   - 解压并放入对应目录

### 6.3 代码生成器配置说明

- **基础配置**：包名、作者、描述等
- **表配置**：表名、表注释、主键等
- **字段配置**：字段名、字段类型、是否必填、是否查询等
- **代码配置**：生成哪些代码文件、是否支持增删改查等

---

## 七、常见问题

### 7.1 Docker 相关问题

#### 问题：端口被占用

**解决方案**：
```bash
# 检查端口占用
# macOS/Linux
lsof -i :3306
lsof -i :6379

# Windows
netstat -ano | findstr :3306
netstat -ano | findstr :6379

# 修改 docker-compose.yml 中的端口映射
ports:
  - "3307:3306"  # 将宿主机端口改为 3307
```

#### 问题：MySQL 初始化失败

**解决方案**：
```bash
# 查看 MySQL 日志
docker-compose logs mysql

# 手动执行 SQL 脚本
docker-compose exec mysql bash
mysql -uroot -p'Zhuoda#123' smart_admin_v3 < /docker-entrypoint-initdb.d/init.sql
```

#### 问题：容器无法启动

**解决方案**：
```bash
# 删除旧容器和数据卷（会删除数据）
docker-compose down -v

# 重新启动
docker-compose up -d

# 查看详细日志
docker-compose logs -f
```

### 7.2 后端启动问题

#### 问题：无法连接数据库

**检查项**：
1. Docker 容器是否正常运行：`docker-compose ps`
2. 数据库配置是否正确（密码、端口等）
3. 防火墙是否阻止连接

#### 问题：日志目录无法创建（macOS）

**已解决**：配置文件已修改为使用 `${user.home}`，会自动创建到用户目录下。

#### 问题：IP 数据文件复制失败

**已解决**：日志目录配置已修复，应用会自动创建日志目录。

### 7.3 前端启动问题

#### 问题：npm install 失败

**解决方案**：
```bash
# 清除缓存
npm cache clean --force

# 删除 node_modules 和 package-lock.json
rm -rf node_modules package-lock.json

# 重新安装
npm install

# 如果还是失败，尝试使用 cnpm 或 yarn
npm install -g cnpm --registry=https://registry.npmmirror.com
cnpm install
```

#### 问题：端口 8080 被占用

**解决方案**：
```bash
# 修改 vite.config.js 中的端口
server: {
    port: 8081  // 改为其他端口
}
```

### 7.4 开发问题

#### 问题：如何查看接口文档？

访问：http://localhost:1024/swagger-ui/index.html

#### 问题：如何调试后端代码？

1. 在 IDE 中以 Debug 模式启动
2. 设置断点
3. 前端调用接口时会停在断点处

#### 问题：如何查看 SQL 执行日志？

项目使用了 P6Spy，SQL 日志会输出到控制台，格式：
```
2024-01-01 10:00:00 | took 10ms | statement | connection 0| url jdbc:mysql://...
SELECT * FROM t_user WHERE id = 1
```

---

## 📚 相关资源

- **官方文档**：https://smartadmin.vip
- **在线预览**：https://preview.smartadmin.vip
- **Gitee 仓库**：https://gitee.com/lab1024/smart-admin
- **GitHub 仓库**：https://github.com/lab1024/smart-admin

---

## 🎯 下一步

1. ✅ 完成环境配置
2. ✅ 成功启动项目
3. ✅ 熟悉项目结构
4. 📖 阅读官方文档了解更多功能
5. 💻 开始开发你的功能模块

---

**祝开发顺利！** 🎉

