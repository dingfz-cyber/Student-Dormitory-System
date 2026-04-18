<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/26
  Time: 14:03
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
    <title>申请修改信息</title>
    <style>
        body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
        .container { max-width: 600px; margin: 0 auto; background: white; padding: 30px; border-radius: 8px; }
        h1 { color: #333; border-bottom: 2px solid #FF9800; padding-bottom: 10px; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input, select { width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px; }
        button { background: #FF9800; color: white; padding: 10px; border: none; border-radius: 4px; cursor: pointer; width: 100%; }
        .back { display: inline-block; margin-bottom: 20px; color: #666; text-decoration: none; }
        .error { background: #f8d7da; color: #721c24; padding: 10px; margin-bottom: 20px; border-radius: 4px; }
        .info { background: #e3f2fd; padding: 10px; border-radius: 4px; margin-bottom: 20px; }
    </style>
</head>
<body>
<div class="container">
    <a href="${pageContext.request.contextPath}/student/profile" class="back">← 返回个人信息</a>
    <h1>申请修改信息</h1>

    <div class="info">
        <strong>当前信息：</strong><br>
        姓名：<%= student.getName() %><br>
        电话：<%= student.getPhone() != null ? student.getPhone() : "未填写" %>
    </div>

    <form action="${pageContext.request.contextPath}/student/profile-edit" method="post">
        <div class="form-group">
            <label>申请修改字段：</label>
            <select name="field" id="field" onchange="toggleInput()">
                <option value="name">姓名</option>
                <option value="phone">电话</option>
            </select>
        </div>

        <div class="form-group" id="nameGroup">
            <label>新姓名：</label>
            <input type="text" name="newName" placeholder="请输入新姓名">
        </div>

        <div class="form-group" id="phoneGroup" style="display: none;">
            <label>新电话：</label>
            <input type="text" name="newPhone" placeholder="请输入新电话">
        </div>

        <button type="submit">提交申请</button>
    </form>
</div>

<script>
    function toggleInput() {
        var field = document.getElementById("field").value;
        var nameGroup = document.getElementById("nameGroup");
        var phoneGroup = document.getElementById("phoneGroup");
        if (field === "name") {
            nameGroup.style.display = "block";
            phoneGroup.style.display = "none";
        } else {
            nameGroup.style.display = "none";
            phoneGroup.style.display = "block";
        }
    }
    toggleInput();
</script>
</body>
</html>