package com.dormitory.servlet;

import com.dormitory.dao.StudentDAO;
import com.dormitory.model.Student;
import com.dormitory.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/admin/student-add")
public class AdminStudentAddServlet extends HttpServlet {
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
        req.getRequestDispatcher("/admin/student-add.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            req.setCharacterEncoding("UTF-8");

            String studentNo = req.getParameter("studentNo");
            String name = req.getParameter("name");
            String gender = req.getParameter("gender");
            String phone = req.getParameter("phone");
            int dormId = Integer.parseInt(req.getParameter("dormId"));

            Student student = new Student(studentNo, name, gender, phone, dormId);
            boolean success = studentDAO.add(student);

            if (success) {
                resp.sendRedirect(req.getContextPath() + "/admin/student-list?msg=add_success");
            } else {
                resp.sendRedirect(req.getContextPath() + "/admin/student-add?error=1");
            }
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/admin/student-add?error=1");
        }
    }
}