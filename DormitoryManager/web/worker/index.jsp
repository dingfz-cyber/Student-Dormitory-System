<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/25
  Time: 19:22
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.dormitory.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"worker".equals(user.getRole())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<html>
<head>
    <title>维修人员首页</title>
    <style>
        body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
        .container { max-width: 1200px; margin: 0 auto; background: white; padding: 20px; border-radius: 8px; }
        h1 { color: #333; border-bottom: 2px solid #4CAF50; padding-bottom: 10px; }
        .menu { display: flex; flex-wrap: wrap; gap: 20px; margin-top: 30px; }
        .menu-item { background: #f9f9f9; padding: 20px; border-radius: 8px; width: 200px; text-align: center; }
        .menu-item a { text-decoration: none; color: #333; font-size: 16px; }
        .logout { float: right; background: #f44336; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; }
    </style>
</head>
<body>
<div class="container">
    <a href="${pageContext.request.contextPath}/logout" class="logout">退出登录</a>
    <h1>维修人员中心</h1>
    <p>欢迎，<%= user.getUsername() %></p>

    <div class="menu">
        <div class="menu-item"><a href="${pageContext.request.contextPath}/worker/repair-list">我的报修单</a></div>
        <div class="menu-item"><a href="${pageContext.request.contextPath}/worker/repair-list">维修进度更新</a></div>
        <div class="menu-item"><a href="${pageContext.request.contextPath}/worker/completed-list">已完成记录</a></div>
        <div class="menu-item"><a href="${pageContext.request.contextPath}/user/message">消息中心</a></div>
    </div>
</div>
</body>
</html>
