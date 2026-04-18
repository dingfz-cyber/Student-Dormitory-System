<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/26
  Time: 14:35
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
    <title>报修申请</title>
    <style>
        body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
        .container { max-width: 600px; margin: 0 auto; background: white; padding: 30px; border-radius: 8px; }
        h1 { color: #333; border-bottom: 2px solid #4CAF50; padding-bottom: 10px; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input, select, textarea { width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px; }
        textarea { height: 100px; resize: vertical; }
        button { background: #4CAF50; color: white; padding: 10px; border: none; border-radius: 4px; cursor: pointer; width: 100%; }
        .back { display: inline-block; margin-bottom: 20px; color: #666; text-decoration: none; }
        .error { background: #f8d7da; color: #721c24; padding: 10px; margin-bottom: 20px; border-radius: 4px; }
        .info { background: #e3f2fd; padding: 10px; border-radius: 4px; margin-bottom: 20px; }
    </style>
</head>
<body>
<div class="container">
    <a href="${pageContext.request.contextPath}/student/index.jsp" class="back">← 返回首页</a>
    <h1>报修申请</h1>

    <div class="info">
        <strong>当前宿舍：</strong> <%= student.getDormName() != null ? student.getDormName() : "未分配" %><br>
        <strong>姓名：</strong> <%= student.getName() %><br>
        <strong>学号：</strong> <%= student.getStudentNo() %>
    </div>

    <%
        String error = request.getParameter("error");
        if ("error".equals(error)) {
    %>
    <div class="error">提交失败，请重试！</div>
    <%
        }
    %>

    <form action="${pageContext.request.contextPath}/student/repair" method="post">
        <input type="hidden" name="dormId" value="<%= student.getDormId() %>">

        <div class="form-group">
            <label>报修类型：</label>
            <select name="repairType" required>
                <option value="">-- 请选择 --</option>
                <option value="空调故障">空调故障</option>
                <option value="水管漏水">水管漏水</option>
                <option value="电路故障">电路故障</option>
                <option value="家具损坏">家具损坏</option>
                <option value="其他">其他</option>
            </select>
        </div>

        <div class="form-group">
            <label>问题描述：</label>
            <textarea name="description" required placeholder="请详细描述问题..."></textarea>
        </div>

        <button type="submit">提交报修</button>
    </form>

    <div style="margin-top: 20px; text-align: center;">
        <a href="${pageContext.request.contextPath}/student/repair?action=list">查看我的报修单</a>
    </div>
</div>
</body>
</html>
