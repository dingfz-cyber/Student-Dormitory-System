package com.dormitory.servlet;

import com.dormitory.dao.StudentDAO;
import com.dormitory.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/admin/student-delete")
public class AdminStudentDeleteServlet extends HttpServlet {
    private StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        int id = Integer.parseInt(req.getParameter("id"));
        boolean success = studentDAO.delete(id);

        if (success) {
            resp.sendRedirect(req.getContextPath() + "/admin/student-list?msg=delete_success");
        } else {
            resp.sendRedirect(req.getContextPath() + "/admin/student-list?error=1");
        }
    }
}