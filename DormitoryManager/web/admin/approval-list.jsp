<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/26
  Time: 14:18
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.dormitory.model.DormitoryApplication" %>
<%@ page import="com.dormitory.model.StudentModifyApplication" %>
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
    <title>审批管理</title>
    <style>
        body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
        .container { max-width: 1200px; margin: 0 auto; background: white; padding: 20px; border-radius: 8px; }
        h1 { color: #333; border-bottom: 2px solid #FF9800; padding-bottom: 10px; }
        .btn-back { background: #666; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th { background: #FF9800; color: white; padding: 12px; text-align: left; }
        td { padding: 10px; border-bottom: 1px solid #ddd; }
        .btn-approve { background: #4CAF50; color: white; padding: 5px 10px; text-decoration: none; border-radius: 3px; }
        .btn-reject { background: #f44336; color: white; padding: 5px 10px; text-decoration: none; border-radius: 3px; margin-left: 5px; }
        .status-pending { color: #FF9800; font-weight: bold; }
        .type-dormitory { color: #2196F3; }
        .type-modify { color: #9C27B0; }
    </style>
</head>
<body>
<div class="container">
    <a href="${pageContext.request.contextPath}/admin/index.jsp" class="btn-back">← 返回首页</a>
    <h1>审批管理</h1>

    <%
        String msg = request.getParameter("msg");
        if ("success".equals(msg)) {
    %>
    <div class="msg success">✅ 审批成功！</div>
    <%
    } else if (request.getParameter("error") != null) {
    %>
    <div class="msg error">❌ 操作失败，请重试！</div>
    <%
        }
    %>

    <table>
        <thead>
        <tr>
            <th>类型</th><th>申请人</th><th>学号</th><th>申请内容</th><th>申请时间</th><th>状态</th><th>操作</th>
        </tr>
        </thead>
        <tbody>
        <%
            List<Object> list = (List<Object>) request.getAttribute("pendingList");
            if (list != null && !list.isEmpty()) {
                for (Object obj : list) {
                    if (obj instanceof DormitoryApplication) {
                        DormitoryApplication app = (DormitoryApplication) obj;
        %>
        <tr>
            <td class="type-dormitory">调宿/退宿</td>
            <td><%= app.getStudentName() %></td>
            <td><%= app.getStudentNo() %></td>
            <td><%= app.getType().equals("change") ? "调宿至 " + app.getTargetDormName() : "退宿申请" %><br><%= app.getReason() %></td>
            <td><%= app.getApplyTime() %></td>
            <td class="status-pending">待审批</td>
            <td>
                <a href="${pageContext.request.contextPath}/admin/approval-action?type=dormitory&id=<%= app.getId() %>&action=1" class="btn-approve" onclick="return confirm('批准该申请？')">批准</a>
                <a href="${pageContext.request.contextPath}/admin/approval-action?type=dormitory&id=<%= app.getId() %>&action=2" class="btn-reject" onclick="return confirm('拒绝该申请？')">拒绝</a>
            </td>
        </tr>
        <%
        } else if (obj instanceof StudentModifyApplication) {
            StudentModifyApplication app = (StudentModifyApplication) obj;
        %>
        <tr>
            <td class="type-modify">信息修改</td>
            <td><%= app.getStudentName() %></td>
            <td><%= app.getStudentNo() %></td>
            <td><%= app.getApplyContent() %></td>
            <td><%= app.getApplyTime() %></td>
            <td class="status-pending">待审批</td>
            <td>
                <a href="${pageContext.request.contextPath}/admin/approval-action?type=modify&id=<%= app.getId() %>&action=1" class="btn-approve" onclick="return confirm('批准该申请？')">批准</a>
                <a href="${pageContext.request.contextPath}/admin/approval-action?type=modify&id=<%= app.getId() %>&action=2" class="btn-reject" onclick="return confirm('拒绝该申请？')">拒绝</a>
            </td>
        </tr>
        <%
                }
            }
        } else {
        %>
        <tr><td colspan="7" style="text-align:center">暂无待审批申请</td></tr>
        <%
            }
        %>
        </tbody>
    </table>
</div>
</body>
</html>
