<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/26
  Time: 15:50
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
    <title>我的报修单</title>
    <style>
        body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
        .container { max-width: 1200px; margin: 0 auto; background: white; padding: 20px; border-radius: 8px; }
        h1 { color: #333; border-bottom: 2px solid #4CAF50; padding-bottom: 10px; }
        .btn-back { background: #666; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th { background: #4CAF50; color: white; padding: 12px; text-align: left; }
        td { padding: 10px; border-bottom: 1px solid #ddd; }
        .status-0 { color: #FF9800; }
        .status-1 { color: #2196F3; }
        .status-2 { color: #9C27B0; }
        .status-3 { color: #4CAF50; }
        .btn-update { background: #FF9800; color: white; padding: 5px 10px; text-decoration: none; border-radius: 3px; }
        .msg { padding: 10px; margin-bottom: 20px; border-radius: 4px; }
        .success { background: #d4edda; color: #155724; }
    </style>
</head>
<body>
<div class="container">
    <a href="${pageContext.request.contextPath}/worker/index.jsp" class="btn-back">← 返回首页</a>
    <h1>我的报修单</h1>

    <%
        String msg = request.getParameter("msg");
        if ("success".equals(msg)) {
    %>
    <div class="msg success">✅ 维修进度更新成功！</div>
    <%
        }
    %>

    <table>
        <thead>
        <tr>
            <th>ID</th><th>学生</th><th>学号</th><th>宿舍</th><th>报修类型</th><th>问题描述</th><th>状态</th><th>申请时间</th><th>操作</th>
        </tr>
        </thead>
        <tbody>
        <%
            List<Repair> list = (List<Repair>) request.getAttribute("repairList");
            if (list != null && !list.isEmpty()) {
                for (Repair r : list) {
                    String statusClass = "status-" + r.getStatus();
        %>
        <tr>
            <td><%= r.getId() %></td>
            <td><%= r.getStudentName() %></td>
            <td><%= r.getStudentNo() %></td>
            <td><%= r.getDormName() %></td>
            <td><%= r.getRepairType() %></td>
            <td><%= r.getDescription() %></td>
            <td class="<%= statusClass %>"><%= r.getStatusName() %></td>
            <td><%= r.getApplyTime() %></td>
            <td>
                <a href="${pageContext.request.contextPath}/worker/update-progress?repairId=<%= r.getId() %>&currentStatus=<%= r.getStatus() %>" class="btn-update">更新进度</a>
            </td>
        </tr>
        <%
            }
        } else {
        %>
        <tr><td colspan="9" style="text-align:center">暂无报修单</td></tr>
        <%
            }
        %>
        </tbody>
    </table>
</div>
</body>
</html>
