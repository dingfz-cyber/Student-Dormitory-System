package com.dormitory.servlet;

import com.dormitory.dao.DormitoryDAO;
import com.dormitory.model.Dormitory;
import com.dormitory.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/dormitory-list")
public class AdminDormitoryListServlet extends HttpServlet {
    private DormitoryDAO dormitoryDAO = new DormitoryDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        List<Dormitory> dormitoryList = dormitoryDAO.findAll();
        req.setAttribute("dormitoryList", dormitoryList);
        req.getRequestDispatcher("/admin/dormitory-list.jsp").forward(req, resp);
    }
}