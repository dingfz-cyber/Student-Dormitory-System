package com.dormitory.servlet;

import com.dormitory.dao.StudentDAO;
import com.dormitory.model.Student;
import com.dormitory.model.User;
import com.dormitory.util.DBUtil;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/student/profile-edit")
public class StudentProfileEditServlet extends HttpServlet {
    private StudentDAO studentDAO = new StudentDAO();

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
        req.setAttribute("student", student);
        req.getRequestDispatcher("/student/profile-edit.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null || !"student".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        try {
            req.setCharacterEncoding("UTF-8");

            String field = req.getParameter("field");
            String newValue = "";
            if ("name".equals(field)) {
                newValue = req.getParameter("newName");
            } else if ("phone".equals(field)) {
                newValue = req.getParameter("newPhone");
            }

            Student student = studentDAO.findById(user.getStudentId());

            // 保存申请到 student_modify_applications 表
            boolean success = false;
            Connection conn = null;
            PreparedStatement pstmt = null;
            try {
                conn = DBUtil.getConnection();
                String sql = "INSERT INTO student_modify_applications (student_id, field_name, old_value, new_value, status) VALUES (?, ?, ?, ?, 0)";
                pstmt = conn.prepareStatement(sql);
                pstmt.setInt(1, user.getStudentId());
                pstmt.setString(2, field);
                if ("name".equals(field)) {
                    pstmt.setString(3, student.getName());
                } else {
                    pstmt.setString(3, student.getPhone());
                }
                pstmt.setString(4, newValue);
                success = pstmt.executeUpdate() > 0;
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                DBUtil.close(null, pstmt, conn);
            }

            if (success) {
                resp.sendRedirect(req.getContextPath() + "/student/profile?msg=apply_success");
            } else {
                resp.sendRedirect(req.getContextPath() + "/student/profile-edit?error=1");
            }
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/student/profile-edit?error=1");
        }
    }
}