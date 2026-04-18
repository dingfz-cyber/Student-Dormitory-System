<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/25
  Time: 19:21
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.dormitory.model.User" %>
<%
    User loginUser = (User) session.getAttribute("user");
    if (loginUser == null || !"admin".equals(loginUser.getRole())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<html>
<head>
    <title>管理员首页</title>
    <style>
        body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
        .container { max-width: 1200px; margin: 0 auto; background: white; padding: 20px; border-radius: 8px; }
        h1 { color: #333; border-bottom: 2px solid #4CAF50; padding-bottom: 10px; }
        .menu { display: flex; flex-wrap: wrap; gap: 20px; margin-top: 30px; }
        .menu-item { background: #f9f9f9; padding: 20px; border-radius: 8px; width: 200px; text-align: center; }
        .menu-item a { text-decoration: none; color: #333; font-size: 16px; }
        .menu-item a:hover { color: #4CAF50; }
        .logout { float: right; background: #f44336; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; }
    </style>
</head>
<body>
<div class="container">
    <a href="${pageContext.request.contextPath}/logout" class="logout">退出登录</a>
    <h1>管理员后台</h1>
    <p>欢迎，<%= loginUser.getUsername() %></p>

    <div class="menu">
        <div class="menu-item"><a href="${pageContext.request.contextPath}/admin/student-list">学生信息管理</a></div>
        <div class="menu-item"><a href="${pageContext.request.contextPath}/admin/dormitory-list">宿舍资源管理</a></div>
        <div class="menu-item"><a href="${pageContext.request.contextPath}/admin/approval-list">审批管理</a></div>
        <div class="menu-item"><a href="${pageContext.request.contextPath}/admin/repair-list">报修管理</a></div>
        <div class="menu-item"><a href="${pageContext.request.contextPath}/admin/payment-list">缴费管理</a></div>
        <div class="menu-item"><a href="${pageContext.request.contextPath}/admin/report">统计报表</a></div>
        <div class="menu-item"><a href="${pageContext.request.contextPath}/admin/message-list">消息中心</a></div>
    </div>
</div>
</body>
</html>