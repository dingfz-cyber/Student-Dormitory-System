<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/26
  Time: 14:02
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.dormitory.model.Student" %>
<%@ page import="com.dormitory.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"student".equals(user.getRole())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    Student student = (Student) request.getAttribute("student");
    if (student == null) {
        response.sendRedirect(request.getContextPath() + "/student/index.jsp");
        return;
    }
%>
<html>
<head>
    <title>个人信息</title>
    <style>
        body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
        .container { max-width: 600px; margin: 0 auto; background: white; padding: 30px; border-radius: 8px; }
        h1 { color: #333; border-bottom: 2px solid #4CAF50; padding-bottom: 10px; }
        .info-row { display: flex; margin-bottom: 15px; padding: 10px; background: #f9f9f9; border-radius: 4px; }
        .info-label { width: 100px; font-weight: bold; color: #666; }
        .info-value { flex: 1; color: #333; }
        .btn-edit { background: #2196F3; color: white; padding: 8px 20px; text-decoration: none; border-radius: 4px; display: inline-block; margin-top: 20px; }
        .btn-back { display: inline-block; margin-bottom: 20px; color: #666; text-decoration: none; }
        .msg { padding: 10px; margin-bottom: 20px; border-radius: 4px; }
        .success { background: #d4edda; color: #155724; }
        .error { background: #f8d7da; color: #721c24; }
    </style>
</head>
<body>
<div class="container">
    <a href="${pageContext.request.contextPath}/student/index.jsp" class="btn-back">← 返回首页</a>
    <h1>个人信息</h1>

    <%
        String msg = request.getParameter("msg");
        if ("apply_success".equals(msg)) {
    %>
    <div class="msg success">✅ 修改申请已提交，请等待审批！</div>
    <%
    } else if ("error".equals(msg)) {
    %>
    <div class="msg error">❌ 操作失败，请重试！</div>
    <%
        }
    %>

    <div class="info-row">
        <div class="info-label">学号：</div>
        <div class="info-value"><%= student.getStudentNo() %></div>
    </div>
    <div class="info-row">
        <div class="info-label">姓名：</div>
        <div class="info-value"><%= student.getName() %></div>
    </div>
    <div class="info-row">
        <div class="info-label">性别：</div>
        <div class="info-value"><%= student.getGender() %></div>
    </div>
    <div class="info-row">
        <div class="info-label">电话：</div>
        <div class="info-value"><%= student.getPhone() != null ? student.getPhone() : "未填写" %></div>
    </div>
    <div class="info-row">
        <div class="info-label">宿舍：</div>
        <div class="info-value"><%= student.getDormName() != null ? student.getDormName() : "未分配" %></div>
    </div>
    <div class="info-row">
        <div class="info-label">状态：</div>
        <div class="info-value"><%= student.getStatus() == 1 ? "在校" : "已离校" %></div>
    </div>

    <a href="${pageContext.request.contextPath}/student/profile-edit" class="btn-edit">申请修改信息</a>
</div>
</body>
</html>
