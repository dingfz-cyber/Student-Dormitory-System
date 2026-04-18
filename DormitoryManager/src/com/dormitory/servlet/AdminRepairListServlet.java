package com.dormitory.servlet;

import com.dormitory.dao.RepairDAO;
import com.dormitory.dao.WorkerDAO;
import com.dormitory.model.Repair;
import com.dormitory.model.User;
import com.dormitory.model.Worker;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/repair-list")
public class AdminRepairListServlet extends HttpServlet {
    private RepairDAO repairDAO = new RepairDAO();
    private WorkerDAO workerDAO = new WorkerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        List<Repair> repairList = repairDAO.findAll();
        List<Worker> workerList = workerDAO.findAll();

        req.setAttribute("repairList", repairList);
        req.setAttribute("workerList", workerList);
        req.getRequestDispatcher("/admin/repair-list.jsp").forward(req, resp);
    }
}