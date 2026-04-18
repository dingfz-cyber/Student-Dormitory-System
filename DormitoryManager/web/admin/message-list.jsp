<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/30
  Time: 11:17
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.dormitory.model.Message" %>
<%@ page import="com.dormitory.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"admin".equals(user.getRole())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<html>
<head>
    <title>消息管理</title>
    <style>
        body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
        .container { max-width: 1200px; margin: 0 auto; background: white; padding: 20px; border-radius: 8px; }
        h1 { color: #333; border-bottom: 2px solid #4CAF50; padding-bottom: 10px; }
        .btn-back { background: #666; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; }
        .btn-send { background: #4CAF50; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; margin-left: 10px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th { background: #4CAF50; color: white; padding: 12px; text-align: left; }
        td { padding: 10px; border-bottom: 1px solid #ddd; }
        .msg { padding: 10px; margin-bottom: 20px; border-radius: 4px; }
        .success { background: #d4edda; color: #155724; }
    </style>
</head>
<body>
<div class="container">
    <a href="${pageContext.request.contextPath}/admin/index.jsp" class="btn-back">← 返回首页</a>
    <a href="${pageContext.request.contextPath}/admin/send-message" class="btn-send">➕ 发送消息</a>
    <h1>消息管理</h1>

    <%
        String msg = request.getParameter("msg");
        if ("send_success".equals(msg)) {
    %>
    <div class="msg success">✅ 消息发送成功！</div>
    <%
        }
    %>

    <table>
        <thead>
        <tr>
            <th>ID</th><th>接收者</th><th>角色</th><th>类型</th><th>标题</th><th>内容</th><th>状态</th><th>发送时间</th>
        </thead>
        <tbody>
        <%
            List<Message> list = (List<Message>) request.getAttribute("messageList");
            if (list != null && !list.isEmpty()) {
                for (Message m : list) {
        %>
        <tr>
            <td><%= m.getId() %></td>
            <td><%= m.getReceiverName() %></td>
            <td><%= "student".equals(m.getReceiverRole()) ? "学生" : "维修人员" %></td>
            <td><%= m.getTypeName() %></td>
            <td><%= m.getTitle() %></td>
            <td><%= m.getContent() %></td>
            <td><%= m.getStatusName() %></td>
            <td><%= m.getCreateTime() %></td>
        </tr>
        <%
            }
        } else {
        %>
        <tr><td colspan="8" style="text-align:center">暂无消息</td></tr>
        <%
            }
        %>
        </tbody>
    </table>
</div>
</body>
</html>
