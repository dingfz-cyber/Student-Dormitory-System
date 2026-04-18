package com.dormitory.servlet;

import com.dormitory.dao.DormitoryApplicationDAO;
import com.dormitory.dao.DormitoryDAO;
import com.dormitory.dao.StudentDAO;
import com.dormitory.dao.StudentModifyApplicationDAO;
import com.dormitory.model.*;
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

@WebServlet("/admin/approval-action")
public class AdminApprovalActionServlet extends HttpServlet {
    private DormitoryApplicationDAO dormitoryApplicationDAO = new DormitoryApplicationDAO();
    private StudentModifyApplicationDAO studentModifyApplicationDAO = new StudentModifyApplicationDAO();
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

        String type = req.getParameter("type");
        int id = Integer.parseInt(req.getParameter("id"));
        int action = Integer.parseInt(req.getParameter("action")); // 1-批准, 2-拒绝

        try {
            if ("dormitory".equals(type)) {
                // 处理调宿/退宿申请
                DormitoryApplication app = dormitoryApplicationDAO.findById(id);
                if (app != null && action == 1) {
                    if ("change".equals(app.getType())) {
                        // 调宿：更新学生宿舍
                        Student student = studentDAO.findById(app.getStudentId());
                        Dormitory oldDorm = dormitoryDAO.findById(student.getDormId());
                        Dormitory newDorm = dormitoryDAO.findById(app.getTargetDormId());

                        if (oldDorm != null && newDorm != null && newDorm.getCurrentCount() < newDorm.getCapacity()) {
                            oldDorm.setCurrentCount(oldDorm.getCurrentCount() - 1);
                            dormitoryDAO.update(oldDorm);
                            newDorm.setCurrentCount(newDorm.getCurrentCount() + 1);
                            if (newDorm.getCurrentCount() >= newDorm.getCapacity()) {
                                newDorm.setStatus(0);
                            }
                            dormitoryDAO.update(newDorm);
                            student.setDormId(app.getTargetDormId());
                            studentDAO.update(student);
                        }
                    } else if ("leave".equals(app.getType())) {
                        // 退宿
                        Student student = studentDAO.findById(app.getStudentId());
                        Dormitory dorm = dormitoryDAO.findById(student.getDormId());
                        if (dorm != null) {
                            dorm.setCurrentCount(dorm.getCurrentCount() - 1);
                            if (dorm.getCurrentCount() < dorm.getCapacity()) {
                                dorm.setStatus(1);
                            }
                            dormitoryDAO.update(dorm);
                        }
                        student.setDormId(null);
                        studentDAO.update(student);
                    }
                }
                dormitoryApplicationDAO.approve(id, action, null);

            } else if ("modify".equals(type)) {
                // 处理信息修改申请
                StudentModifyApplication app = studentModifyApplicationDAO.findById(id);
                if (app != null && action == 1) {
                    Student student = studentDAO.findById(app.getStudentId());
                    if ("name".equals(app.getFieldName())) {
                        student.setName(app.getNewValue());
                    } else if ("phone".equals(app.getFieldName())) {
                        student.setPhone(app.getNewValue());
                    }
                    studentDAO.update(student);
                }
                studentModifyApplicationDAO.approve(id, action);
            }

            resp.sendRedirect(req.getContextPath() + "/admin/approval-list?msg=success");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/admin/approval-list?error=1");
        }
    }
}