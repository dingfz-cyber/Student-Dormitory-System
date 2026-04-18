<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/25
  Time: 19:50
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.dormitory.model.Student" %>
<%@ page import="com.dormitory.model.Dormitory" %>
<%@ page import="com.dormitory.model.User" %>
<%@ page import="java.util.List" %>
<%
  User user = (User) session.getAttribute("user");
  if (user == null || !"admin".equals(user.getRole())) {
    response.sendRedirect(request.getContextPath() + "/login.jsp");
    return;
  }
%>
<html>
<head>
  <title>修改学生</title>
  <style>
    body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
    .container { max-width: 600px; margin: 0 auto; background: white; padding: 30px; border-radius: 8px; }
    .form-group { margin-bottom: 15px; }
    label { display: block; margin-bottom: 5px; font-weight: bold; }
    input, select { width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px; }
    button { background: #2196F3; color: white; padding: 10px; border: none; border-radius: 4px; cursor: pointer; width: 100%; }
    .error { background: #f8d7da; color: #721c24; padding: 10px; margin-bottom: 20px; border-radius: 4px; }
    .back { display: inline-block; margin-bottom: 20px; color: #666; text-decoration: none; }
  </style>
</head>
<body>
<div class="container">
  <a href="${pageContext.request.contextPath}/admin/student-list" class="back">← 返回列表</a>
  <h2>修改学生</h2>

  <%
    String error = request.getParameter("error");
    if ("1".equals(error)) {
  %>
  <div class="error">修改失败，请重试！</div>
  <%
    }

    Student s = (Student) request.getAttribute("student");
    List<Dormitory> dormList = (List<Dormitory>) request.getAttribute("dormList");
    if (s == null) {
  %>
  <div class="error">学生不存在！</div>
  <%
      return;
    }
  %>

  <form action="${pageContext.request.contextPath}/admin/student-edit" method="post">
    <input type="hidden" name="id" value="<%= s.getId() %>">

    <div class="form-group">
      <label>学号：</label>
      <input type="text" name="studentNo" value="<%= s.getStudentNo() %>" required>
    </div>
    <div class="form-group">
      <label>姓名：</label>
      <input type="text" name="name" value="<%= s.getName() %>" required>
    </div>
    <div class="form-group">
      <label>性别：</label>
      <select name="gender">
        <option value="男" <%= "男".equals(s.getGender()) ? "selected" : "" %>>男</option>
        <option value="女" <%= "女".equals(s.getGender()) ? "selected" : "" %>>女</option>
      </select>
    </div>
    <div class="form-group">
      <label>电话：</label>
      <input type="text" name="phone" value="<%= s.getPhone() != null ? s.getPhone() : "" %>">
    </div>
    <div class="form-group">
      <label>宿舍：</label>
      <select name="dormId" required>
        <option value="">-- 请选择宿舍 --</option>
        <%
          if (dormList != null) {
            for (Dormitory d : dormList) {
              String dormName = d.getBuilding() + "-" + d.getRoomNo();
              int remaining = d.getCapacity() - d.getCurrentCount();
              boolean selected = (s.getDormId() != null && s.getDormId() == d.getId());
        %>
        <option value="<%= d.getId() %>" <%= selected ? "selected" : "" %>>
          <%= dormName %> (剩余 <%= remaining %> 床)
        </option>
        <%
            }
          }
        %>
      </select>
    </div>
    <div class="form-group">
      <label>状态：</label>
      <select name="status">
        <option value="1" <%= s.getStatus() == 1 ? "selected" : "" %>>在校</option>
        <option value="0" <%= s.getStatus() == 0 ? "selected" : "" %>>已离校</option>
      </select>
    </div>
    <button type="submit">保存修改</button>
  </form>
</div>
</body>
</html>