<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/26
  Time: 14:43
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.dormitory.model.Repair" %>
<%@ page import="com.dormitory.model.Worker" %>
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
  <title>报修管理</title>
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
    select { padding: 5px; }
    .btn-assign { background: #FF9800; color: white; padding: 5px 10px; text-decoration: none; border-radius: 3px; display: inline-block; }
    .msg { padding: 10px; margin-bottom: 20px; border-radius: 4px; }
    .success { background: #d4edda; color: #155724; }
    .error { background: #f8d7da; color: #721c24; }
  </style>
</head>
<body>
<div class="container">
  <a href="${pageContext.request.contextPath}/admin/index.jsp" class="btn-back">← 返回首页</a>
  <h1>报修管理</h1>

  <%
    String msg = request.getParameter("msg");
    if ("assign_success".equals(msg)) {
  %>
  <div class="msg success">✅ 派单成功！</div>
  <%
  } else if (request.getParameter("error") != null) {
  %>
  <div class="msg error">❌ 操作失败，请重试！</div>
  <%
    }

    List<Repair> repairList = (List<Repair>) request.getAttribute("repairList");
    List<Worker> workerList = (List<Worker>) request.getAttribute("workerList");
  %>

  <table>
    <thead>
    <tr>
      <th>ID</th><th>学生</th><th>学号</th><th>宿舍</th><th>报修类型</th><th>问题描述</th><th>维修人员</th><th>状态</th><th>申请时间</th><th>操作</th>
    </tr>
    </thead>
    <tbody>
    <%
      if (repairList != null && !repairList.isEmpty()) {
        for (Repair r : repairList) {
          String statusClass = "status-" + r.getStatus();
    %>
    <tr>
      <td><%= r.getId() %></td>
      <td><%= r.getStudentName() %></td>
      <td><%= r.getStudentNo() %></td>
      <td><%= r.getDormName() %></td>
      <td><%= r.getRepairType() %></td>
      <td><%= r.getDescription() %></td>
      <td><%= r.getWorkerName() != null ? r.getWorkerName() : "未派单" %></td>
      <td class="<%= statusClass %>"><%= r.getStatusName() %></td>
      <td><%= r.getApplyTime() %></td>
      <td>
        <% if (r.getStatus() == 0 && workerList != null && !workerList.isEmpty()) { %>
        <form action="${pageContext.request.contextPath}/admin/assign-repair" method="get" style="display: inline;">
          <input type="hidden" name="repairId" value="<%= r.getId() %>">
          <select name="workerId" required>
            <option value="">选择维修工</option>
            <% for (Worker w : workerList) { %>
            <option value="<%= w.getId() %>"><%= w.getName() %></option>
            <% } %>
          </select>
          <button type="submit" class="btn-assign">派单</button>
        </form>
        <% } else if (r.getStatus() == 1) { %>
        <span>已派单</span>
        <% } else { %>
        <span>-</span>
        <% } %>
      </td>
    </tr>
    <%
      }
    } else {
    %>
    <tr><td colspan="10" style="text-align:center">暂无报修记录</td></tr>
    <%
      }
    %>
    </tbody>
  </table>
</div>
</body>
</html>
