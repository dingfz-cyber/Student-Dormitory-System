<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/26
  Time: 11:40
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.dormitory.model.User" %>
<%@ page import="com.dormitory.model.Student" %>
<%@ page import="com.dormitory.model.Dormitory" %>
<%@ page import="java.util.List" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"student".equals(user.getRole())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    Student student = (Student) request.getAttribute("student");
    List<Dormitory> dormList = (List<Dormitory>) request.getAttribute("dormitoryList");
    if (student == null) {
        response.sendRedirect(request.getContextPath() + "/student/index.jsp");
        return;
    }
%>
<html>
<head>
    <title>宿舍申请</title>
    <style>
        body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
        .container { max-width: 600px; margin: 0 auto; background: white; padding: 30px; border-radius: 8px; }
        h1 { color: #333; border-bottom: 2px solid #FF9800; padding-bottom: 10px; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        select, textarea { width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px; }
        textarea { height: 80px; resize: vertical; }
        button { background: #FF9800; color: white; padding: 10px; border: none; border-radius: 4px; cursor: pointer; width: 100%; }
        .back { display: inline-block; margin-bottom: 20px; color: #666; text-decoration: none; }
        .error { background: #f8d7da; color: #721c24; padding: 10px; margin-bottom: 20px; border-radius: 4px; }
        .success { background: #d4edda; color: #155724; padding: 10px; margin-bottom: 20px; border-radius: 4px; }
        .info { background: #e3f2fd; padding: 10px; border-radius: 4px; margin-bottom: 20px; }
    </style>
</head>
<body>
<div class="container">
    <a href="${pageContext.request.contextPath}/student/index.jsp" class="back">← 返回首页</a>
    <h1>宿舍申请</h1>

    <div class="info">
        <strong>当前宿舍：</strong> <%= student.getDormName() != null ? student.getDormName() : "未分配" %><br>
        <strong>姓名：</strong> <%= student.getName() %><br>
        <strong>学号：</strong> <%= student.getStudentNo() %>
    </div>

    <%
        String msg = request.getParameter("msg");
        if ("success".equals(msg)) {
    %>
    <div class="success">✅ 申请已提交，请等待管理员审批！</div>
    <%
    } else if ("error".equals(msg)) {
    %>
    <div class="error">❌ 提交失败，请重试！</div>
    <%
        }
    %>

    <form action="${pageContext.request.contextPath}/student/dormitory-apply" method="post">
        <div class="form-group">
            <label>申请类型：</label>
            <select name="type" id="type" onchange="toggleDormSelect()">
                <option value="leave">退宿申请</option>
                <option value="change">调宿申请</option>
            </select>
        </div>

        <div class="form-group" id="dormSelectGroup" style="display: none;">
            <label>目标宿舍：</label>
            <select name="targetDormId">
                <option value="">-- 请选择 --</option>
                <%
                    if (dormList != null) {
                        for (Dormitory d : dormList) {
                            int remaining = d.getCapacity() - d.getCurrentCount();
                            if (d.getStatus() == 1 && remaining > 0 && (student.getDormId() == null || d.getId() != student.getDormId())) {
                %>
                <option value="<%= d.getId() %>">
                    <%= d.getBuilding() %>-<%= d.getRoomNo() %> (剩余 <%= remaining %> 床)
                </option>
                <%
                            }
                        }
                    }
                %>
            </select>
        </div>

        <div class="form-group">
            <label>申请原因：</label>
            <textarea name="reason" required placeholder="请填写申请原因..."></textarea>
        </div>

        <button type="submit">提交申请</button>
    </form>
</div>

<script>
    function toggleDormSelect() {
        var type = document.getElementById("type").value;
        var dormGroup = document.getElementById("dormSelectGroup");
        if (type === "change") {
            dormGroup.style.display = "block";
        } else {
            dormGroup.style.display = "none";
        }
    }
    // 页面加载时调用一次
    toggleDormSelect();
</script>
</body>
</html>
