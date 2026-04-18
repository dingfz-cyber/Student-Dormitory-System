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

@WebServlet("/student/my-dorm")
public class StudentDormitoryServlet extends HttpServlet {
    private StudentDAO studentDAO = new StudentDAO();
    private DormitoryDAO dormitoryDAO = new DormitoryDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null || !"student".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        Student student = studentDAO.findById(user.getStudentId());

        // 获取当前宿舍信息
        Dormitory dorm = null;
        List<Student> dormMates = null;
        if (student.getDormId() != null && student.getDormId() > 0) {
            dorm = dormitoryDAO.findById(student.getDormId());
            // 查询同宿舍成员（不包括自己）
            dormMates = studentDAO.findByDormId(student.getDormId(), student.getId());
        }

        req.setAttribute("student", student);
        req.setAttribute("dorm", dorm);
        req.setAttribute("dormMates", dormMates);
        req.getRequestDispatcher("/student/my-dorm.jsp").forward(req, resp);
    }
}