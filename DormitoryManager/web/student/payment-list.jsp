<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/26
  Time: 16:24
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.dormitory.model.Payment" %>
<%@ page import="com.dormitory.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"student".equals(user.getRole())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<html>
<head>
    <title>我的缴费记录</title>
    <style>
        body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
        .container { max-width: 1000px; margin: 0 auto; background: white; padding: 20px; border-radius: 8px; }
        h1 { color: #333; border-bottom: 2px solid #4CAF50; padding-bottom: 10px; }
        .btn-back { background: #666; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th { background: #4CAF50; color: white; padding: 12px; text-align: left; }
        td { padding: 10px; border-bottom: 1px solid #ddd; }
        .status-paid { color: green; font-weight: bold; }
        .status-unpaid { color: red; font-weight: bold; }
        .btn-pay { background: #FF9800; color: white; padding: 5px 10px; text-decoration: none; border-radius: 3px; }
        .msg { padding: 10px; margin-bottom: 20px; border-radius: 4px; }
        .success { background: #d4edda; color: #155724; }
    </style>
</head>
<body>
<div class="container">
    <a href="${pageContext.request.contextPath}/student/index.jsp" class="btn-back">← 返回首页</a>
    <h1>我的缴费记录</h1>

    <%
        String msg = request.getParameter("msg");
        if ("pay_success".equals(msg)) {
    %>
    <div class="msg success">✅ 缴费成功！</div>
    <%
        }
    %>

    <table>
        <thead>
        <tr>
            <th>ID</th><th>缴费类型</th><th>金额</th><th>状态</th><th>缴费时间</th><th>操作</th>
        </tr>
        </thead>
        <tbody>
        <%
            List<Payment> list = (List<Payment>) request.getAttribute("paymentList");
            if (list != null && !list.isEmpty()) {
                for (Payment p : list) {
        %>
        <tr>
            <td><%= p.getId() %></td>
            <td><%= p.getPaymentType() %></td>
            <td>¥<%= p.getAmount() %></td>
            <td class="<%= p.getStatus() == 1 ? "status-paid" : "status-unpaid" %>">
                <%= p.getStatus() == 1 ? "已缴费" : "未缴费" %>
            </td>
            <td><%= p.getPaymentTime() != null ? p.getPaymentTime() : "-" %></td>
            <td>
                <% if (p.getStatus() == 0) { %>
                <a href="${pageContext.request.contextPath}/student/payment?action=pay&id=<%= p.getId() %>" class="btn-pay">去缴费</a>
                <% } else { %>
                <span>-</span>
                <% } %>
            </td>
        </tr>
        <%
            }
        } else {
        %>
        <tr><td colspan="6" style="text-align:center">暂无缴费记录</td></tr>
        <%
            }
        %>
        </tbody>
    </table>
</div>
</body>
</html>
