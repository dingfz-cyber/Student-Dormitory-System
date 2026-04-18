package com.dormitory.servlet;

import com.dormitory.dao.UserDAO;
import com.dormitory.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        User user = userDAO.login(username, password);

        if (user != null) {
            HttpSession session = req.getSession();
            session.setAttribute("user", user);

            // 根据角色跳转不同页面
            String role = user.getRole();
            if ("admin".equals(role)) {
                resp.sendRedirect(req.getContextPath() + "/admin/index.jsp");
            } else if ("student".equals(role)) {
                resp.sendRedirect(req.getContextPath() + "/student/index.jsp");
            } else if ("worker".equals(role)) {
                resp.sendRedirect(req.getContextPath() + "/worker/index.jsp");
            } else {
                resp.sendRedirect(req.getContextPath() + "/login.jsp?error=1");
            }
        } else {
            resp.sendRedirect(req.getContextPath() + "/login.jsp?error=1");
        }
    }
}