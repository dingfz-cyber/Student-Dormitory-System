<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/26
  Time: 15:51
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.dormitory.model.Repair" %>
<%@ page import="com.dormitory.model.User" %>
<%
  User user = (User) session.getAttribute("user");
  if (user == null || !"worker".equals(user.getRole())) {
    response.sendRedirect(request.getContextPath() + "/login.jsp");
    return;
  }

  Repair repair = (Repair) request.getAttribute("repair");
  int currentStatus = (int) request.getAttribute("currentStatus");
  if (repair == null) {
    response.sendRedirect(request.getContextPath() + "/worker/repair-list");
    return;
  }
%>
<html>
<head>
  <title>更新维修进度</title>
  <style>
    body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
    .container { max-width: 600px; margin: 0 auto; background: white; padding: 30px; border-radius: 8px; }
    h1 { color: #333; border-bottom: 2px solid #FF9800; padding-bottom: 10px; }
    .form-group { margin-bottom: 15px; }
    label { display: block; margin-bottom: 5px; font-weight: bold; }
    select { width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px; }
    button { background: #FF9800; color: white; padding: 10px; border: none; border-radius: 4px; cursor: pointer; width: 100%; }
    .back { display: inline-block; margin-bottom: 20px; color: #666; text-decoration: none; }
    .info { background: #e3f2fd; padding: 10px; border-radius: 4px; margin-bottom: 20px; }
  </style>
</head>
<body>
<div class="container">
  <a href="${pageContext.request.contextPath}/worker/repair-list" class="back">← 返回列表</a>
  <h1>更新维修进度</h1>

  <div class="info">
    <strong>报修信息：</strong><br>
    学生：<%= repair.getStudentName() %>（<%= repair.getStudentNo() %>）<br>
    宿舍：<%= repair.getDormName() %><br>
    类型：<%= repair.getRepairType() %><br>
    问题：<%= repair.getDescription() %><br>
    当前状态：<%= repair.getStatusName() %>
  </div>

  <form action="${pageContext.request.contextPath}/worker/update-progress" method="post">
    <input type="hidden" name="repairId" value="<%= repair.getId() %>">

    <div class="form-group">
      <label>更新状态：</label>
      <select name="newStatus" required>
        <option value="">-- 请选择 --</option>
        <% if (currentStatus < 1) { %>
        <option value="1">已受理</option>
        <% } %>
        <% if (currentStatus < 2) { %>
        <option value="2">维修中</option>
        <% } %>
        <% if (currentStatus < 3) { %>
        <option value="3">维修完成</option>
        <% } %>
      </select>
    </div>

    <button type="submit">确认更新</button>
  </form>
</div>
</body>
</html>
