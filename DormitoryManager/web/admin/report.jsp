<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/30
  Time: 10:45
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.dormitory.model.DormitoryStat" %>
<%@ page import="com.dormitory.model.User" %>
<%@ page import="java.math.BigDecimal" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"admin".equals(user.getRole())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<html>
<head>
    <title>统计报表</title>
    <style>
        body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
        .container { max-width: 1200px; margin: 0 auto; background: white; padding: 20px; border-radius: 8px; }
        h1 { color: #333; border-bottom: 2px solid #4CAF50; padding-bottom: 10px; }
        .btn-back { background: #666; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; }
        .stats-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 20px; margin: 20px 0; }
        .stat-card { background: #f9f9f9; padding: 20px; border-radius: 8px; text-align: center; }
        .stat-number { font-size: 32px; font-weight: bold; color: #4CAF50; }
        .stat-label { color: #666; margin-top: 10px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th { background: #4CAF50; color: white; padding: 12px; text-align: left; }
        td { padding: 10px; border-bottom: 1px solid #ddd; }
        .progress-bar { background: #e0e0e0; border-radius: 10px; height: 20px; width: 100%; overflow: hidden; }
        .progress-fill { background: #4CAF50; height: 100%; border-radius: 10px; }
        h2 { margin-top: 30px; color: #333; }
    </style>
</head>
<body>
<div class="container">
    <a href="${pageContext.request.contextPath}/admin/index.jsp" class="btn-back">← 返回首页</a>
    <h1>📊 统计报表</h1>

    <div class="stats-grid">
        <div class="stat-card">
            <div class="stat-number"><%= request.getAttribute("studentCount") %></div>
            <div class="stat-label">学生总数</div>
        </div>
        <div class="stat-card">
            <div class="stat-number"><%= request.getAttribute("activeStudentCount") %></div>
            <div class="stat-label">在校学生</div>
        </div>
        <div class="stat-card">
            <div class="stat-number"><%= request.getAttribute("totalDormCount") %></div>
            <div class="stat-label">宿舍总数</div>
        </div>
        <div class="stat-card">
            <div class="stat-number"><%= request.getAttribute("emptyBeds") %></div>
            <div class="stat-label">空余床位</div>
        </div>
        <div class="stat-card">
            <div class="stat-number"><%= request.getAttribute("occupancyRate") %>%</div>
            <div class="stat-label">入住率</div>
        </div>
    </div>

    <h2>📋 宿舍入住明细</h2>
    <table>
        <thead>
        <tr><th>宿舍</th><th>容量</th><th>已入住</th><th>剩余床位</th><th>入住率</th> </tr>
        </thead>
        <tbody>
        <%
            List<DormitoryStat> dormStats = (List<DormitoryStat>) request.getAttribute("dormStats");
            if (dormStats != null && !dormStats.isEmpty()) {
                for (DormitoryStat d : dormStats) {
                    double rate = d.getOccupancyRate();
        %>
        <tr>
            <td><%= d.getBuilding() %>-<%= d.getRoomNo() %></td>
            <td><%= d.getCapacity() %></td>
            <td><%= d.getCurrentCount() %></td>
            <td><%= d.getRemaining() %></td>
            <td>
                <div class="progress-bar">
                    <div class="progress-fill" style="width: <%= rate %>%"></div>
                </div>
                <%= String.format("%.1f", rate) %>%
            </td>
        </tr>
        <%
            }
        } else {
        %>
        <tr><td colspan="5">暂无宿舍数据</td></tr>
        <%
            }
        %>
        </tbody>
    </table>

    <h2>🔧 报修统计</h2>
    <div class="stats-grid">
        <div class="stat-card">
            <div class="stat-number"><%= request.getAttribute("pendingRepair") %></div>
            <div class="stat-label">待派单</div>
        </div>
        <div class="stat-card">
            <div class="stat-number"><%= request.getAttribute("processingRepair") %></div>
            <div class="stat-label">处理中</div>
        </div>
        <div class="stat-card">
            <div class="stat-number"><%= request.getAttribute("completedRepair") %></div>
            <div class="stat-label">已完成</div>
        </div>
    </div>

    <h2>💰 缴费统计</h2>
    <div class="stats-grid">
        <div class="stat-card">
            <div class="stat-number"><%= request.getAttribute("paidCount") %></div>
            <div class="stat-label">已缴费笔数</div>
        </div>
        <div class="stat-card">
            <div class="stat-number"><%= request.getAttribute("unpaidCount") %></div>
            <div class="stat-label">未缴费笔数</div>
        </div>
        <div class="stat-card">
            <div class="stat-number">¥<%= request.getAttribute("paidAmount") %></div>
            <div class="stat-label">已缴费总金额</div>
        </div>
    </div>
</div>
</body>
</html>
