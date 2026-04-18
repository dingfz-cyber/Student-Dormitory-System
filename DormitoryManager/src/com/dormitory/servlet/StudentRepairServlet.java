package com.dormitory.servlet;

import com.dormitory.dao.RepairDAO;
import com.dormitory.dao.StudentDAO;
import com.dormitory.model.Repair;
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

@WebServlet("/student/repair")
public class StudentRepairServlet extends HttpServlet {
    private RepairDAO repairDAO = new RepairDAO();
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

        String action = req.getParameter("action");
        if ("list".equals(action)) {
            // 查看我的报修单
            List<Repair> repairList = repairDAO.findByStudentId(user.getStudentId());
            req.setAttribute("repairList", repairList);
            req.getRequestDispatcher("/student/repair-list.jsp").forward(req, resp);
        } else {
            // 显示报修表单
            Student student = studentDAO.findById(user.getStudentId());
            req.setAttribute("student", student);
            req.getRequestDispatcher("/student/repair-apply.jsp").forward(req, resp);
        }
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

            int dormId = Integer.parseInt(req.getParameter("dormId"));
            String repairType = req.getParameter("repairType");
            String description = req.getParameter("description");

            Repair repair = new Repair();
            repair.setStudentId(user.getStudentId());
            repair.setDormId(dormId);
            repair.setRepairType(repairType);
            repair.setDescription(description);

            boolean success = repairDAO.add(repair);

            if (success) {
                resp.sendRedirect(req.getContextPath() + "/student/repair?action=list&msg=success");
            } else {
                resp.sendRedirect(req.getContextPath() + "/student/repair?msg=error");
            }
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/student/repair?msg=error");
        }
    }
}