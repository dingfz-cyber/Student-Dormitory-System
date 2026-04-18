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
import java.util.List;

@WebServlet("/worker/completed-list")
public class WorkerCompletedListServlet extends HttpServlet {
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

        // 查询已完成（status=3）的报修单
        List<Repair> completedList = repairDAO.findCompletedByWorkerId(user.getWorkerId());
        req.setAttribute("completedList", completedList);
        req.getRequestDispatcher("/worker/completed-list.jsp").forward(req, resp);
    }
}