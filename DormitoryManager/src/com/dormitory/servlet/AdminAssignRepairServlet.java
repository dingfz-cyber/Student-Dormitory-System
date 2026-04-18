package com.dormitory.servlet;

import com.dormitory.dao.RepairDAO;
import com.dormitory.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/admin/assign-repair")
public class AdminAssignRepairServlet extends HttpServlet {
    private RepairDAO repairDAO = new RepairDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        int repairId = Integer.parseInt(req.getParameter("repairId"));
        int workerId = Integer.parseInt(req.getParameter("workerId"));

        boolean success = repairDAO.assign(repairId, workerId);

        if (success) {
            resp.sendRedirect(req.getContextPath() + "/admin/repair-list?msg=assign_success");
        } else {
            resp.sendRedirect(req.getContextPath() + "/admin/repair-list?error=1");
        }
    }
}