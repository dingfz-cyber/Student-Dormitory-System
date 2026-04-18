package com.dormitory.servlet;

import com.dormitory.dao.RepairDAO;
import com.dormitory.model.Repair;
import com.dormitory.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/worker/update-progress")
public class WorkerUpdateRepairServlet extends HttpServlet {
    private RepairDAO repairDAO = new RepairDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null || !"worker".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        int repairId = Integer.parseInt(req.getParameter("repairId"));
        int currentStatus = Integer.parseInt(req.getParameter("currentStatus"));
        Repair repair = repairDAO.findById(repairId);

        req.setAttribute("repair", repair);
        req.setAttribute("currentStatus", currentStatus);
        req.getRequestDispatcher("/worker/update-progress.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null || !"worker".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        int repairId = Integer.parseInt(req.getParameter("repairId"));
        int newStatus = Integer.parseInt(req.getParameter("newStatus"));

        boolean success = repairDAO.updateStatus(repairId, newStatus);

        if (success) {
            resp.sendRedirect(req.getContextPath() + "/worker/repair-list?msg=success");
        } else {
            resp.sendRedirect(req.getContextPath() + "/worker/repair-list?error=1");
        }
    }
}