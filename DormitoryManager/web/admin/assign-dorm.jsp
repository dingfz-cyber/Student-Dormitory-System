<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/25
  Time: 20:50
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.dormitory.model.Student" %>
<%@ page import="com.dormitory.model.Dormitory" %>
<%@ page import="java.util.List" %>
<%@ page import="com.dormitory.model.User" %>
<%
    User loginUser = (User) session.getAttribute("user");
    if (loginUser == null || !"admin".equals(loginUser.getRole())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    Student student = (Student) request.getAttribute("student");
    List<Dormitory> dormList = (List<Dormitory>) request.getAttribute("dormitoryList");
    if (student == null || dormList == null) {
        response.sendRedirect(request.getContextPath() + "/admin/student-list");
        return;
    }
%>
<html>
<head>
    <title>分配宿舍</title>
    <style>
        body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
        .container { max-width: 600px; margin: 0 auto; background: white; padding: 30px; border-radius: 8px; }
        h1 { color: #333; border-bottom: 2px solid #FF9800; padding-bottom: 10px; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        select { width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px; }
        button { background: #FF9800; color: white; padding: 10px; border: none; border-radius: 4px; cursor: pointer; width: 100%; }
        .back { display: inline-block; margin-bottom: 20px; color: #666; text-decoration: none; }
        .error { background: #f8d7da; color: #721c24; padding: 10px; margin-bottom: 20px; border-radius: 4px; }
        .info { background: #e3f2fd; padding: 10px; border-radius: 4px; margin-bottom: 20px; }
    </style>
</head>
<body>
<div class="container">
    <a href="${pageContext.request.contextPath}/admin/student-list" class="back">← 返回列表</a>
    <h1>分配宿舍</h1>

    <div class="info">
        <strong>学生信息：</strong><br>
        姓名：<%= student.getName() %><br>
        学号：<%= student.getStudentNo() %><br>
        当前宿舍：<%= student.getDormId() != null && student.getDormId() > 0 ? student.getDormId() : "未分配" %>
    </div>

    <%
        String error = request.getParameter("error");
        if ("1".equals(error)) {
    %>
    <div class="error">分配失败，请重试！</div>
    <%
        }
    %>

    <form action="${pageContext.request.contextPath}/admin/assign-dorm" method="post">
        <input type="hidden" name="studentId" value="<%= student.getId() %>">

        <div class="form-group">
            <label>选择宿舍：</label>
            <select name="dormId" required>
                <option value="">-- 请选择 --</option>
                <%
                    for (Dormitory d : dormList) {
                        int remaining = d.getCapacity() - d.getCurrentCount();
                        if (d.getStatus() == 1 && remaining > 0) {
                %>
                <option value="<%= d.getId() %>">
                    <%= d.getBuilding() %>-<%= d.getRoomNo() %> (剩余 <%= remaining %> 床)
                </option>
                <%
                        }
                    }
                %>
            </select>
        </div>

        <button type="submit">确认分配</button>
    </form>
</div>
</body>
</html>