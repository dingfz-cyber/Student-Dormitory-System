<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/25
  Time: 19:39
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.dormitory.model.Student" %>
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
  <title>学生信息管理</title>
  <style>
    body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
    .container { max-width: 1200px; margin: 0 auto; background: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
    h1 { color: #333; border-bottom: 2px solid #4CAF50; padding-bottom: 10px; }
    .btn-add { display: inline-block; background: #4CAF50; color: white; padding: 10px 20px; text-decoration: none; border-radius: 4px; margin: 20px 0; }
    .btn-back { background: #666; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; }
    table { width: 100%; border-collapse: collapse; margin-top: 20px; }
    th { background: #4CAF50; color: white; padding: 12px; text-align: left; }
    td { padding: 10px; border-bottom: 1px solid #ddd; }
    .btn-edit { background: #2196F3; color: white; padding: 5px 10px; text-decoration: none; border-radius: 3px; }
    .btn-delete { background: #f44336; color: white; padding: 5px 10px; text-decoration: none; border-radius: 3px; margin-left: 5px; }
    .btn-assign { background: #FF9800; color: white; padding: 5px 10px; text-decoration: none; border-radius: 3px; margin-left: 5px; }
    .msg { padding: 10px; margin: 10px 0; border-radius: 4px; }
    .success { background: #d4edda; color: #155724; }
    .error { background: #f8d7da; color: #721c24; }
  </style>
</head>
<body>
<div class="container">
  <a href="${pageContext.request.contextPath}/admin/index.jsp" class="btn-back">← 返回首页</a>
  <h1>学生信息管理</h1>

  <%
    String msg = request.getParameter("msg");
    if ("add_success".equals(msg)) {
  %>
  <div class="msg success">✅ 学生添加成功！</div>
  <%
  } else if ("update_success".equals(msg)) {
  %>
  <div class="msg success">✅ 学生修改成功！</div>
  <%
  } else if ("delete_success".equals(msg)) {
  %>
  <div class="msg success">✅ 学生删除成功！</div>
  <%
  } else if ("assign_success".equals(msg)) {
  %>
  <div class="msg success">✅ 宿舍分配成功！</div>
  <%
  } else if (request.getParameter("error") != null) {
  %>
  <div class="msg error">❌ 操作失败，请重试！</div>
  <%
    }
  %>

  <a href="${pageContext.request.contextPath}/admin/student-add" class="btn-add">➕ 新增学生</a>

  <table>
    <thead>
    <tr>
      <th>ID</th><th>学号</th><th>姓名</th><th>性别</th><th>电话</th><th>宿舍</th><th>状态</th><th>操作</th>
    </tr>
    </thead>
    <tbody>
    <%
      List<Student> list = (List<Student>) request.getAttribute("studentList");
      if (list != null && !list.isEmpty()) {
        for (Student s : list) {
    %>
    <tr>
      <td><%= s.getId() %></td>
      <td><%= s.getStudentNo() %></td>
      <td><%= s.getName() %></td>
      <td><%= s.getGender() %></td>
      <td><%= s.getPhone() %></td>
      <td><%= s.getDormName() %></td>
      <td><%= s.getStatus() == 1 ? "在校" : "已离校" %></td>
      <td>
        <a href="${pageContext.request.contextPath}/admin/student-edit?id=<%= s.getId() %>" class="btn-edit">修改</a>
        <a href="${pageContext.request.contextPath}/admin/student-delete?id=<%= s.getId() %>" class="btn-delete" onclick="return confirm('确定删除？')">删除</a>
        <a href="${pageContext.request.contextPath}/admin/assign-dorm?studentId=<%= s.getId() %>" class="btn-assign">分配宿舍</a>
      </td>
    </tr>
    <%
      }
    } else {
    %>
    <tr><td colspan="8" style="text-align:center">暂无数据</td></tr>
    <%
      }
    %>
    </tbody>
  </table>
</div>
</body>
</html>