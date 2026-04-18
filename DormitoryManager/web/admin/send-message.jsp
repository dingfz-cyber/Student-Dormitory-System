<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/30
  Time: 11:18
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.dormitory.model.User" %>
<%
    User admin = (User) session.getAttribute("user");
    if (admin == null || !"admin".equals(admin.getRole())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<html>
<head>
    <title>发送消息</title>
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
    </style>
</head>
<body>
<div class="container">
    <a href="${pageContext.request.contextPath}/admin/message-list" class="back">← 返回列表</a>
    <h1>发送消息</h1>

    <%
        String error = request.getParameter("error");
        if ("1".equals(error)) {
    %>
    <div class="error">发送失败，请重试！</div>
    <%
        }
    %>

    <form action="${pageContext.request.contextPath}/admin/send-message" method="post">
        <div class="form-group">
            <label>接收者：</label>
            <select name="userId" required>
                <option value="">-- 请选择 --</option>
                <%
                    List<User> userList = (List<User>) request.getAttribute("userList");
                    if (userList != null) {
                        for (User u : userList) {
                %>
                <option value="<%= u.getId() %>">
                    <%= u.getUsername() %> (<%= "student".equals(u.getRole()) ? "学生" : "维修人员" %>)
                </option>
                <%
                        }
                    }
                %>
            </select>
        </div>

        <div class="form-group">
            <label>消息类型：</label>
            <select name="type" required>
                <option value="notice">系统通知</option>
                <option value="approve">审批通知</option>
                <option value="repair">报修通知</option>
                <option value="payment">缴费通知</option>
            </select>
        </div>

        <div class="form-group">
            <label>标题：</label>
            <input type="text" name="title" required>
        </div>

        <div class="form-group">
            <label>内容：</label>
            <textarea name="content" required></textarea>
        </div>

        <div class="form-group">
            <label>跳转链接（可选）：</label>
            <input type="text" name="linkUrl" placeholder="例如：/student/repair-list">
        </div>

        <button type="submit">发送消息</button>
    </form>
</div>
</body>
</html>
