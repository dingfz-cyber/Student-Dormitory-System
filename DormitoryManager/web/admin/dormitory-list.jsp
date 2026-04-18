<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/25
  Time: 20:19
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.dormitory.model.Dormitory" %>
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
  <title>宿舍管理</title>
  <style>
    body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
    .container { max-width: 1000px; margin: 0 auto; background: white; padding: 20px; border-radius: 8px; }
    h1 { color: #333; border-bottom: 2px solid #4CAF50; padding-bottom: 10px; }
    .btn-back { background: #666; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; }
    table { width: 100%; border-collapse: collapse; margin-top: 20px; }
    th { background: #4CAF50; color: white; padding: 12px; text-align: left; }
    td { padding: 10px; border-bottom: 1px solid #ddd; }
    .status-ok { color: green; }
    .status-full { color: red; }
  </style>
</head>
<body>
<div class="container">
  <a href="${pageContext.request.contextPath}/admin/index.jsp" class="btn-back">← 返回首页</a>
  <h1>宿舍资源管理</h1>

  <table>
    <thead>
    <tr><th>ID</th><th>楼栋</th><th>房间号</th><th>容量</th><th>已入住</th><th>剩余床位</th><th>状态</th></tr>
    </thead>
    <tbody>
    <%
      List<Dormitory> list = (List<Dormitory>) request.getAttribute("dormitoryList");
      if (list != null && !list.isEmpty()) {
        for (Dormitory d : list) {
    %>
    <tr>
      <td><%= d.getId() %></td>
      <td><%= d.getBuilding() %></td>
      <td><%= d.getRoomNo() %></td>
      <td><%= d.getCapacity() %></td>
      <td><%= d.getCurrentCount() %></td>
      <td><%= d.getCapacity() - d.getCurrentCount() %></td>
      <td class="<%= d.getStatus() == 1 ? "status-ok" : "status-full" %>">
        <%= d.getStatus() == 1 ? "可用" : "已满" %>
      </td>
    </tr>
    <%
      }
    } else {
    %>
    <tr><td colspan="7" style="text-align:center">暂无宿舍数据</td></tr>
    <%
      }
    %>
    </tbody>
  </table>
</div>
</body>
</html>