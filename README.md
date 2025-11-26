# ideaFusion 协作系统

一个基于 Spring Boot + MyBatis 的后端与 Vue3 + ElementPlus 的前端协作管理系统。支持用户注册/登录、组与任务管理、条目提交与审核、通知发布与确认等功能。

## 项目结构
- `backend/` 后端服务（Spring Boot 3）
- `frontend/` 前端应用（Vue3 + Vite）
- `db/schema.sql` MySQL 建表脚本

## 快速启动
1. 安装依赖
   - MySQL（Homebrew）：`brew install mysql`
   - Node.js 与 npm：`brew install node`（或使用现有安装）
   - Maven：`brew install maven`
   - JDK：`brew install openjdk`（本项目已在 JDK 25 测试）

2. 启动并初始化 MySQL
   - 启动服务：`mysql.server start`
   - 创建数据库：
     ```sh
     mysql -u root -e "CREATE DATABASE IF NOT EXISTS team_collab_db CHARACTER SET utf8mb4;"
     ```
   - 导入表结构：
     ```sh
     mysql -u root team_collab_db < db/schema.sql
     ```

3. 启动后端服务
   - 打包：`mvn -f backend/pom.xml -DskipTests package`
   - 运行（默认使用本机 MySQL，支持通过环境变量覆盖）：
     ```sh
     DB_URL='jdbc:mysql://localhost:3306/team_collab_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Shanghai' \
     DB_USER='root' DB_PASS='' \
     JAVA_HOME=/opt/homebrew/opt/openjdk PATH=/opt/homebrew/opt/openjdk/bin:$PATH \
     java -jar backend/target/collab-backend-0.1.0.jar
     ```
   - 服务地址：`http://localhost:8080/`

4. 启动前端应用
   - 安装依赖：`cd frontend && npm install`
   - 开发模式：`npm run dev`
   - 访问地址：`http://localhost:5173/`

### Windows 快速启动
1. 安装依赖
   - MySQL：使用 MySQL Installer 安装 MySQL Server 8.0（记住 root 密码）
   - Node.js 与 npm：从官网安装或使用包管理器
   - Maven：下载并配置到 `Path`
   - JDK：安装并设置 `JAVA_HOME` 与 `Path`

2. 启动并初始化 MySQL
   - 启动服务：
     - CMD：`net start MySQL80`
     - PowerShell：`Start-Service -Name MySQL80`
   - 创建数据库（CMD/PowerShell 均可）：
     ```bat
     mysql -u root -p
     CREATE DATABASE IF NOT EXISTS team_collab_db CHARACTER SET utf8mb4;
     EXIT;
     ```
   - 导入表结构：
     ```bat
     mysql -u root -p team_collab_db < db\schema.sql
     ```

3. 启动后端服务
   - 打包：`mvn -f backend\pom.xml -DskipTests package`
   - 运行（CMD）：
     ```bat
     set DB_URL=jdbc:mysql://localhost:3306/team_collab_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Shanghai
     set DB_USER=root
     set DB_PASS=
     java -jar backend\target\collab-backend-0.1.0.jar
     ```
   - 运行（PowerShell）：
     ```powershell
     $env:DB_URL='jdbc:mysql://localhost:3306/team_collab_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Shanghai'
     $env:DB_USER='root'
     $env:DB_PASS=''
     java -jar backend\target\collab-backend-0.1.0.jar
     ```
   - 服务地址：`http://localhost:8080/`

4. 启动前端应用
   - 安装依赖：
     ```bat
     cd frontend
     npm install
     npm run dev
     ```
   - 访问地址：`http://localhost:5173/`

## 配置说明
- 后端数据源配置：`backend/src/main/resources/application.yml:4-8`
  - 默认指向 `jdbc:mysql://localhost:3306/team_collab_db`
  - 可通过环境变量 `DB_URL`、`DB_USER`、`DB_PASS` 覆盖
- 关闭自动 SQL 初始化（避免不兼容语句）：`backend/src/main/resources/application.yml:11-14`
- 前端 API 基址：`frontend/src/api/index.js:2`（`http://localhost:8080/api`）
- CORS 允许来源：`backend/src/main/java/com/example/collab/config/WebConfig.java:9`（`http://localhost:5173`）

## 环境区分与部署
### macOS
- 开发环境
  - 安装：`brew install mysql maven node openjdk`
  - 启动 MySQL：`mysql.server start`
  - 初始化与导入：
    ```sh
    mysql -u root -e "CREATE DATABASE IF NOT EXISTS team_collab_db CHARACTER SET utf8mb4;"
    mysql -u root team_collab_db < db/schema.sql
    ```
  - 启动后端：
    ```sh
    DB_URL='jdbc:mysql://localhost:3306/team_collab_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Shanghai' \
    DB_USER='root' DB_PASS='' \
    JAVA_HOME=/opt/homebrew/opt/openjdk PATH=/opt/homebrew/opt/openjdk/bin:$PATH \
    java -jar backend/target/collab-backend-0.1.0.jar
    ```
  - 启动前端：`cd frontend && npm install && npm run dev`（默认 `http://localhost:5173/`）
  - CORS：默认允许 `http://localhost:5173`（`WebConfig.java:9`）
- 生产环境
  - 前端构建：`cd frontend && npm run build`（输出 `frontend/dist`）
  - Nginx 部署示例：
    ```nginx
    server {
      listen 80;
      server_name your-domain.com;
      root /path/to/frontend/dist;
      location / { try_files $uri $uri/ /index.html; }
      location /api {
        proxy_pass http://127.0.0.1:8080/api;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
      }
    }
    ```
  - 数据库账号：使用独立应用账号并强密码，更新后端运行环境变量 `DB_USER/DB_PASS`
  - CORS：将 `allowedOrigins` 改为你的前端域名

### Windows
- 开发环境
  - 安装 MySQL：使用 MySQL Installer（选择 MySQL Server 8.0）
  - 启动 MySQL 服务：
    - 命令提示符（CMD）：`net start MySQL80`
    - PowerShell：`Start-Service -Name MySQL80`
  - 创建库与导入：
    ```bat
    mysql -u root -p
    CREATE DATABASE IF NOT EXISTS team_collab_db CHARACTER SET utf8mb4;
    EXIT;
    mysql -u root -p team_collab_db < db\schema.sql
    ```
  - 安装 JDK 与 Maven：
    - 安装 JDK（如 `C:\Program Files\Java\jdk-25`），设置环境变量 `JAVA_HOME` 与 `Path`
    - 安装 Maven 并加入 `Path`
  - 启动后端（CMD）：
    ```bat
    set DB_URL=jdbc:mysql://localhost:3306/team_collab_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Shanghai
    set DB_USER=root
    set DB_PASS=
    java -jar backend\target\collab-backend-0.1.0.jar
    ```
    启动后端（PowerShell）：
    ```powershell
    $env:DB_URL='jdbc:mysql://localhost:3306/team_collab_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Shanghai'
    $env:DB_USER='root'
    $env:DB_PASS=''
    java -jar backend\target\collab-backend-0.1.0.jar
    ```
  - 启动前端：
    ```bat
    cd frontend
    npm install
    npm run dev
    ```
- 生产环境
  - 前端构建：`cd frontend && npm run build`
  - 部署建议：
    - 使用 Nginx for Windows 静态托管 `dist` 并反向代理 `/api` 到后端
    - 或使用 IIS + URL Rewrite 实现反向代理
  - CORS：将后端 `allowedOrigins` 配置为你的前端域名
  - 防火墙：开放 80（前端）与后端监听端口（默认 8080）

## 常用接口
- 用户
  - `POST /api/users/register` 注册，Body：`{ nickname, password }`
  - `POST /api/users/login` 登录，Body：`{ nickname, password }`
  - `GET /api/users` 用户列表
  - `GET /api/users/me?id` 查询当前用户信息
  - `PATCH /api/users/me` 更新当前用户信息
  - `PATCH /api/users/{id}/freeze` 冻结用户；`PATCH /api/users/{id}/unfreeze` 解冻用户
- 搜索
  - `GET /api/search?q` 综合搜索（成员/组/任务）
- 组
  - `POST /api/groups` 创建组（默认 `status=0` 待审核）
  - `GET /api/groups?status` 按状态查询组
  - `PATCH /api/groups/{id}/status` 更新组状态
  - `DELETE /api/groups/{id}/disband` 解散组
  - `POST /api/groups/{id}/transfer` 权限转让，Body：`{ oldLeaderId, newLeaderId }`
- 用户-组关系
  - `POST /api/usergroups/apply` 申请加入组，Body：`{ userId, groupId }`
  - `GET /api/usergroups/applications?groupId` 查看待审成员
  - `PATCH /api/usergroups/update` 更新成员状态，Body：`{ userId, groupId, status }`
  - `DELETE /api/usergroups/{groupId}/member/{userId}` 移除成员
- 任务
  - `POST /api/tasks` 创建任务，Body：`{ groupId, publisherId, title, content, deadline, isValid }`
  - `PUT /api/tasks/{id}` 更新任务
  - `DELETE /api/tasks/{id}` 删除任务
  - `GET /api/tasks` 全部任务；`GET /api/tasks?groupId` 按组查询
- 条目
  - `POST /api/entries` 提交条目，Body：`{ taskId, submitterId, summary, content, auditStatus }`
  - `GET /api/entries?taskId` 按任务查询；`GET /api/entries?needAudit=1` 待审核列表
- 审核条目
  - `POST /api/auditentries` 审核条目并更新状态，Body：`{ entryId, auditorId, auditResult, description }`
- 通知
  - `POST /api/notifications` 发布通知，Body：`{ publisherId, groupId|null, title, content, isPinned }`
  - `GET /api/notifications` 全部通知；`GET /api/notifications?groupId` 按组查询
- 通知确认
  - `POST /api/notificationconfirmations?notificationId&userId` 确认通知

## 故障排查
- 前端提示“网络错误”：通常是后端返回 500。检查浏览器 Network 面板的响应；后端日志可查看启动终端输出。
- MySQL 启动失败：检查 `mysql.server status` 与数据目录 `SHOW VARIABLES LIKE 'datadir';`（Homebrew 默认 `/opt/homebrew/var/mysql`）
- 数据库脚本导入报错：确认已创建 `team_collab_db` 且使用 MySQL 8.0+；`db/schema.sql` 为下划线命名，兼容 MySQL。

## 数据持久化
- 当前使用 MySQL 持久化，重启后数据仍在。
- 数据库：`team_collab_db`
- 数据目录（Homebrew 安装）：`/opt/homebrew/var/mysql`

## 安全建议
- 创建独立应用账号而非 `root`：
  ```sql
  CREATE USER 'app'@'localhost' IDENTIFIED BY '安全密码';
  GRANT ALL PRIVILEGES ON team_collab_db.* TO 'app'@'localhost';
  FLUSH PRIVILEGES;
  ```
  启动后端时使用该账号：设置 `DB_USER='app'`、`DB_PASS='安全密码'`

## 开发提示
- 后端命名与数据库采用下划线风格（`map-underscore-to-camel-case` 已启用），实体类使用驼峰属性，MyBatis 负责映射。
- 前端使用 Axios，错误统一在拦截器处理；后端返回结构为 `{ error_code, msg, data }`。

## 许可证
本项目用于学习与演示目的，未附加许可证条款。请在生产环境使用前完善安全与审计策略。
