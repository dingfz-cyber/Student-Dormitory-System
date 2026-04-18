package com.dormitory.servlet;

import com.dormitory.dao.*;
import com.dormitory.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import com.dormitory.model.DormitoryStat;

@WebServlet("/admin/report")
public class AdminReportServlet extends HttpServlet {
    private StudentDAO studentDAO = new StudentDAO();
    private DormitoryDAO dormitoryDAO = new DormitoryDAO();
    private RepairDAO repairDAO = new RepairDAO();
    private PaymentDAO paymentDAO = new PaymentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        // 学生统计
        int studentCount = studentDAO.count();
        int activeStudentCount = studentDAO.countByStatus(1);

        // 宿舍统计
        List<DormitoryStat> dormStats = dormitoryDAO.getStat();
        int totalDormCount = dormStats.size();
        int totalCapacity = 0;
        int totalCurrent = 0;
        for (DormitoryStat stat : dormStats) {
            totalCapacity += stat.getCapacity();
            totalCurrent += stat.getCurrentCount();
        }
        int emptyBeds = totalCapacity - totalCurrent;
        double occupancyRate = totalCapacity > 0 ? (totalCurrent * 100.0 / totalCapacity) : 0;

        // 报修统计
        int pendingRepair = repairDAO.countByStatus(0);  // 待派单
        int processingRepair = repairDAO.countByStatus(1) + repairDAO.countByStatus(2); // 已派单 + 维修中
        int completedRepair = repairDAO.countByStatus(3);  // 已完成

        // 缴费统计
        BigDecimal paidAmount = paymentDAO.sumPaidAmount();
        int paidCount = paymentDAO.countByStatus(1);
        int unpaidCount = paymentDAO.countByStatus(0);

        req.setAttribute("studentCount", studentCount);
        req.setAttribute("activeStudentCount", activeStudentCount);
        req.setAttribute("dormStats", dormStats);
        req.setAttribute("totalDormCount", totalDormCount);
        req.setAttribute("totalCapacity", totalCapacity);
        req.setAttribute("totalCurrent", totalCurrent);
        req.setAttribute("emptyBeds", emptyBeds);
        req.setAttribute("occupancyRate", String.format("%.1f", occupancyRate));
        req.setAttribute("pendingRepair", pendingRepair);
        req.setAttribute("processingRepair", processingRepair);
        req.setAttribute("completedRepair", completedRepair);
        req.setAttribute("paidAmount", paidAmount);
        req.setAttribute("paidCount", paidCount);
        req.setAttribute("unpaidCount", unpaidCount);

        req.getRequestDispatcher("/admin/report.jsp").forward(req, resp);
    }
}