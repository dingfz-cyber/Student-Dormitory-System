<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/30
  Time: 11:25
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.dormitory.model.Student" %>
<%@ page import="com.dormitory.model.Dormitory" %>
<%@ page import="java.util.List" %>
<%@ page import="com.dormitory.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"student".equals(user.getRole())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    Student student = (Student) request.getAttribute("student");
    Dormitory dorm = (Dormitory) request.getAttribute("dorm");
    List<Student> dormMates = (List<Student>) request.getAttribute("dormMates");
%>
<html>
<head>
    <title>我的宿舍</title>
    <style>
        body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
        .container { max-width: 800px; margin: 0 auto; background: white; padding: 20px; border-radius: 8px; }
        h1 { color: #333; border-bottom: 2px solid #4CAF50; padding-bottom: 10px; }
        .btn-back { background: #666; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; }
        .info-card { background: #f9f9f9; padding: 20px; border-radius: 8px; margin: 20px 0; }
        .info-row { display: flex; margin-bottom: 10px; }
        .info-label { width: 100px; font-weight: bold; color: #666; }
        .info-value { flex: 1; color: #333; }
        table { width: 100%; border-collapse: collapse; margin-top: 10px; }
        th, td { padding: 8px; text-align: left; border-bottom: 1px solid #ddd; }
        th { background: #f0f0f0; }
        .apply-status { margin-top: 20px; padding: 15px; background: #e3f2fd; border-radius: 8px; }
        .status-pending { color: #FF9800; }
        .status-approved { color: #4CAF50; }
        .status-rejected { color: #f44336; }
        .btn-apply { background: #FF9800; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; display: inline-block; margin-top: 10px; }
    </style>
</head>
<body>
<div class="container">
    <a href="${pageContext.request.contextPath}/student/index.jsp" class="btn-back">← 返回首页</a>
    <h1>我的宿舍</h1>

    <div class="info-card">
        <div class="info-row">
            <div class="info-label">当前宿舍：</div>
            <div class="info-value">
                <% if (dorm != null) { %>
                <%= dorm.getBuilding() %>-<%= dorm.getRoomNo() %>
                <% } else { %>
                未分配宿舍
                <% } %>
            </div>
        </div>
        <div class="info-row">
            <div class="info-label">床位信息：</div>
            <div class="info-value">
                <% if (dorm != null) { %>
                已入住 <%= dorm.getCurrentCount() %> 人 / 共 <%= dorm.getCapacity() %> 床
                （剩余 <%= dorm.getCapacity() - dorm.getCurrentCount() %> 床）
                <% } else { %>
                -
                <% } %>
            </div>
        </div>
    </div>

    <% if (dormMates != null && !dormMates.isEmpty()) { %>
    <h2>同宿舍成员</h2>
    <table>
        <thead>
        <tr><th>姓名</th><th>学号</th><th>性别</th><th>电话</th> </thead>
        <tbody>
        <%
            for (Student mate : dormMates) {
        %>
        <tr>
            <td><%= mate.getName() %></td>
            <td><%= mate.getStudentNo() %></td>
            <td><%= mate.getGender() %></td>
            <td><%= mate.getPhone() != null ? mate.getPhone() : "-" %></td>
        </tr>
        <%
            }
        %>
        </tbody>
    </table>
    <% } %>

    <div class="apply-status">
        <h3>宿舍申请状态</h3>
        <p>如需调宿或退宿，请点击下方按钮提交申请。</p>
        <a href="${pageContext.request.contextPath}/student/dormitory-apply" class="btn-apply">申请调宿/退宿</a>
    </div>
</div>
</body>
</html>
