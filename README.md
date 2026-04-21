# 汽车管理系统（Vue3 + Spring Boot）

一个小体量的前后端分离示例：
- 前端：Vue3 + Vite
- 后端：Spring Boot 3
- 存储：内存（`List`），不使用数据库

## 功能

- 查询车辆列表
- 新增车辆
- 编辑车辆
- 删除车辆
- 简单参数校验

## 目录结构

```text
backend/   Spring Boot API
frontend/  Vue3 页面
```

## 运行方式

### 1) 启动后端

要求：JDK 17+，Maven 3.9+

```bash
cd backend
mvn spring-boot:run
```

后端地址：`http://localhost:8080`

### 2) 启动前端

要求：Node.js 18+

```bash
cd frontend
npm install
npm run dev
```

前端地址：`http://localhost:5173`

## 接口说明

- `GET /api/cars` 查询全部
- `GET /api/cars/{id}` 查询单个
- `POST /api/cars` 新增
- `PUT /api/cars/{id}` 修改
- `DELETE /api/cars/{id}` 删除

请求体示例（POST/PUT）：

```json
{
  "brand": "BMW",
  "model": "X5",
  "year": 2022,
  "plateNumber": "京A12345",
  "status": "可用"
}
```
