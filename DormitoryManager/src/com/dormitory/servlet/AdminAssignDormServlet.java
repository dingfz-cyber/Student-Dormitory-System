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

@WebServlet("/admin/assign-dorm")
public class AdminAssignDormServlet extends HttpServlet {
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

        int studentId = Integer.parseInt(req.getParameter("studentId"));
        Student student = studentDAO.findById(studentId);
        List<Dormitory> dormList = dormitoryDAO.findAll();

        req.setAttribute("student", student);
        req.setAttribute("dormitoryList", dormList);
        req.getRequestDispatcher("/admin/assign-dorm.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        try {
            int studentId = Integer.parseInt(req.getParameter("studentId"));
            int dormId = Integer.parseInt(req.getParameter("dormId"));

            // 获取学生和宿舍信息
            Student student = studentDAO.findById(studentId);
            Dormitory dorm = dormitoryDAO.findById(dormId);

            if (student == null || dorm == null) {
                resp.sendRedirect(req.getContextPath() + "/admin/assign-dorm?studentId=" + studentId + "&error=1");
                return;
            }

            // 检查宿舍是否有空位
            if (dorm.getCurrentCount() >= dorm.getCapacity()) {
                resp.sendRedirect(req.getContextPath() + "/admin/assign-dorm?studentId=" + studentId + "&error=1");
                return;
            }

            // 更新学生宿舍
            student.setDormId(dormId);
            studentDAO.update(student);

            // 更新宿舍入住人数
            dorm.setCurrentCount(dorm.getCurrentCount() + 1);
            if (dorm.getCurrentCount() >= dorm.getCapacity()) {
                dorm.setStatus(0); // 已满
            }
            dormitoryDAO.update(dorm);

            resp.sendRedirect(req.getContextPath() + "/admin/student-list?msg=assign_success");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/admin/student-list?error=1");
        }
    }
}
