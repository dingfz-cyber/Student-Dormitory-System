package com.dormitory.servlet;

import com.dormitory.dao.DormitoryApplicationDAO;
import com.dormitory.dao.DormitoryDAO;
import com.dormitory.dao.StudentDAO;
import com.dormitory.model.Dormitory;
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
import java.sql.SQLException;
import java.sql.Types;
import java.util.List;

@WebServlet("/student/dormitory-apply")
public class StudentDormitoryApplyServlet extends HttpServlet {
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
        List<Dormitory> dormList = dormitoryDAO.findAll();

        req.setAttribute("student", student);
        req.setAttribute("dormitoryList", dormList);
        req.getRequestDispatcher("/student/dormitory-apply.jsp").forward(req, resp);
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

            String type = req.getParameter("type");
            String reason = req.getParameter("reason");
            Integer targetDormId = null;

            if ("change".equals(type)) {
                String targetDormIdStr = req.getParameter("targetDormId");
                if (targetDormIdStr != null && !targetDormIdStr.isEmpty()) {
                    targetDormId = Integer.parseInt(targetDormIdStr);
                }
            }

            boolean success = false;
            Connection conn = null;
            PreparedStatement pstmt = null;
            try {
                conn = DBUtil.getConnection();
                String sql = "INSERT INTO dormitory_applications (student_id, type, target_dorm_id, reason, status) VALUES (?, ?, ?, ?, ?)";
                pstmt = conn.prepareStatement(sql);
                pstmt.setInt(1, user.getStudentId());
                pstmt.setString(2, type);
                if (targetDormId != null) {
                    pstmt.setInt(3, targetDormId);
                } else {
                    pstmt.setNull(3, Types.INTEGER);
                }
                pstmt.setString(4, reason);
                pstmt.setInt(5, 0);
                success = pstmt.executeUpdate() > 0;
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                DBUtil.close(null, pstmt, conn);
            }

            if (success) {
                resp.sendRedirect(req.getContextPath() + "/student/dormitory-apply?msg=success");
            } else {
                resp.sendRedirect(req.getContextPath() + "/student/dormitory-apply?msg=error");
            }
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/student/dormitory-apply?msg=error");
        }
    }
}