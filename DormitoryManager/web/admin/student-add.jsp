<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/25
  Time: 19:50
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.dormitory.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"admin".equals(user.getRole())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<html>
<head>
    <title>新增学生</title>
    <style>
        body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
        .container { max-width: 600px; margin: 0 auto; background: white; padding: 30px; border-radius: 8px; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input, select { width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px; }
        button { background: #4CAF50; color: white; padding: 10px; border: none; border-radius: 4px; cursor: pointer; width: 100%; }
        .error { background: #f8d7da; color: #721c24; padding: 10px; margin-bottom: 20px; border-radius: 4px; }
        .back { display: inline-block; margin-bottom: 20px; color: #666; text-decoration: none; }
    </style>
</head>
<body>
<div class="container">
    <a href="${pageContext.request.contextPath}/admin/student-list" class="back">← 返回列表</a>
    <h2>新增学生</h2>

    <%
        String error = request.getParameter("error");
        if ("1".equals(error)) {
    %>
    <div class="error">添加失败，请重试！</div>
    <%
        }
    %>

    <form action="${pageContext.request.contextPath}/admin/student-add" method="post">
        <div class="form-group">
            <label>学号：</label>
            <input type="text" name="studentNo" required>
        </div>
        <div class="form-group">
            <label>姓名：</label>
            <input type="text" name="name" required>
        </div>
        <div class="form-group">
            <label>性别：</label>
            <select name="gender">
                <option value="男">男</option>
                <option value="女">女</option>
            </select>
        </div>
        <div class="form-group">
            <label>电话：</label>
            <input type="text" name="phone">
        </div>
        <div class="form-group">
            <label>宿舍ID：</label>
            <input type="number" name="dormId">
        </div>
        <button type="submit">提交保存</button>
    </form>
</div>
</body>
</html>
