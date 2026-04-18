<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/30
  Time: 11:05
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.dormitory.model.Message" %>
<%@ page import="com.dormitory.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || (!"student".equals(user.getRole()) && !"worker".equals(user.getRole()))) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    String role = user.getRole();
    String backUrl = "student".equals(role) ? "/student/index.jsp" : "/worker/index.jsp";
%>
<html>
<head>
    <title>我的消息</title>
    <style>
        body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
        .container { max-width: 1000px; margin: 0 auto; background: white; padding: 20px; border-radius: 8px; }
        h1 { color: #333; border-bottom: 2px solid #4CAF50; padding-bottom: 10px; }
        .btn-back { background: #666; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th { background: #4CAF50; color: white; padding: 12px; text-align: left; }
        td { padding: 10px; border-bottom: 1px solid #ddd; }
        .unread { font-weight: bold; background-color: #fff3e0; }
        .read { color: #666; }
        .badge { display: inline-block; padding: 2px 8px; border-radius: 12px; font-size: 12px; }
        .badge-unread { background: #f44336; color: white; }
        .badge-read { background: #ccc; color: #666; }
        .btn-read { background: #2196F3; color: white; padding: 3px 8px; text-decoration: none; border-radius: 3px; font-size: 12px; }
    </style>
</head>
<body>
<div class="container">
    <a href="${pageContext.request.contextPath}<%= backUrl %>" class="btn-back">← 返回首页</a>
    <h1>我的消息</h1>

    <%
        int unreadCount = (int) request.getAttribute("unreadCount");
    %>
    <div style="margin-bottom: 15px;">
        共有 <strong><%= unreadCount %></strong> 条未读消息
    </div>

    <table>
        <thead>
        <tr><th>类型</th><th>标题</th><th>内容</th><th>时间</th><th>状态</th><th>操作</th> </tr>
        </thead>
        <tbody>
        <%
            List<Message> list = (List<Message>) request.getAttribute("messageList");
            if (list != null && !list.isEmpty()) {
                for (Message m : list) {
                    String rowClass = m.getStatus() == 0 ? "unread" : "read";
        %>
        <tr class="<%= rowClass %>">
            <td><%= m.getTypeName() %></td>
            <td><%= m.getTitle() %></td>
            <td><%= m.getContent() %></td>
            <td><%= m.getCreateTime() %></td>
            <td>
                <span class="badge <%= m.getStatus() == 0 ? "badge-unread" : "badge-read" %>">
                    <%= m.getStatusName() %>
                </span>
            </td>
            <td>
                <% if (m.getStatus() == 0) { %>
                <a href="${pageContext.request.contextPath}/user/mark-read?id=<%= m.getId() %>" class="btn-read">标为已读</a>
                <% } else { %>
                -
                <% } %>
            </td>
        </tr>
        <%
            }
        } else {
        %>
        <tr><td colspan="6" style="text-align:center">暂无消息</td></tr>
        <%
            }
        %>
        </tbody>
    </table>
</div>
</body>
</html>