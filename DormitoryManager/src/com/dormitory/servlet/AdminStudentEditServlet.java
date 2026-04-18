package com.dormitory.servlet;

import com.dormitory.dao.DormitoryDAO;
import com.dormitory.dao.StudentDAO;
import com.dormitory.model.Dormitory;
import com.dormitory.model.Student;
import com.dormitory.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/student-edit")
public class AdminStudentEditServlet extends HttpServlet {
    private StudentDAO studentDAO = new StudentDAO();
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

        int id = Integer.parseInt(req.getParameter("id"));
        Student student = studentDAO.findById(id);
        List<Dormitory> dormList = dormitoryDAO.findAll();

        req.setAttribute("student", student);
        req.setAttribute("dormList", dormList);
        req.getRequestDispatcher("/admin/student-edit.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            req.setCharacterEncoding("UTF-8");

            int id = Integer.parseInt(req.getParameter("id"));
            String studentNo = req.getParameter("studentNo");
            String name = req.getParameter("name");
            String gender = req.getParameter("gender");
            String phone = req.getParameter("phone");
            int dormId = Integer.parseInt(req.getParameter("dormId"));
            int status = Integer.parseInt(req.getParameter("status"));

            Student student = new Student();
            student.setId(id);
            student.setStudentNo(studentNo);
            student.setName(name);
            student.setGender(gender);
            student.setPhone(phone);
            student.setDormId(dormId);
            student.setStatus(status);

            boolean success = studentDAO.update(student);

            if (success) {
                resp.sendRedirect(req.getContextPath() + "/admin/student-list?msg=update_success");
            } else {
                resp.sendRedirect(req.getContextPath() + "/admin/student-edit?id=" + id + "&error=1");
            }
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/admin/student-list?error=1");
        }
    }
}