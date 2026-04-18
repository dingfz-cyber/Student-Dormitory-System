<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/30
  Time: 11:12
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.dormitory.model.Repair" %>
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
    <title>已完成记录</title>
    <style>
        body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
        .container { max-width: 1000px; margin: 0 auto; background: white; padding: 20px; border-radius: 8px; }
        h1 { color: #333; border-bottom: 2px solid #4CAF50; padding-bottom: 10px; }
        .btn-back { background: #666; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th { background: #4CAF50; color: white; padding: 12px; text-align: left; }
        td { padding: 10px; border-bottom: 1px solid #ddd; }
        .status-completed { color: #4CAF50; font-weight: bold; }
    </style>
</head>
<body>
<div class="container">
    <a href="${pageContext.request.contextPath}/worker/index.jsp" class="btn-back">← 返回首页</a>
    <h1>已完成记录</h1>

    <table>
        <thead>
        <tr>
            <th>ID</th><th>学生</th><th>学号</th><th>宿舍</th><th>报修类型</th><th>问题描述</th><th>完成时间</th>
        </thead>
        <tbody>
        <%
            List<Repair> list = (List<Repair>) request.getAttribute("completedList");
            if (list != null && !list.isEmpty()) {
                for (Repair r : list) {
        %>
        <tr>
            <td><%= r.getId() %></td>
            <td><%= r.getStudentName() %></td>
            <td><%= r.getStudentNo() %></td>
            <td><%= r.getDormName() %></td>
            <td><%= r.getRepairType() %></td>
            <td><%= r.getDescription() %></td>
            <td><%= r.getFinishTime() != null ? r.getFinishTime() : "-" %></td>
        </tr>
        <%
            }
        } else {
        %>
        <tr><td colspan="7" style="text-align:center">暂无已完成记录</td></tr>
        <%
            }
        %>
        </tbody>
    </table>
</div>
</body>
</html>
