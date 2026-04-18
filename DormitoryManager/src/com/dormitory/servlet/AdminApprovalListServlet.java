package com.dormitory.servlet;

import com.dormitory.dao.DormitoryApplicationDAO;
import com.dormitory.dao.StudentModifyApplicationDAO;
import com.dormitory.model.DormitoryApplication;
import com.dormitory.model.StudentModifyApplication;
import com.dormitory.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/admin/approval-list")
public class AdminApprovalListServlet extends HttpServlet {
    private DormitoryApplicationDAO dormitoryApplicationDAO = new DormitoryApplicationDAO();
    private StudentModifyApplicationDAO studentModifyApplicationDAO = new StudentModifyApplicationDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        // 获取所有待审批申请
        List<Object> pendingList = new ArrayList<>();

        // 调宿/退宿申请
        List<DormitoryApplication> dormApps = dormitoryApplicationDAO.findPending();
        pendingList.addAll(dormApps);

        // 信息修改申请
        List<StudentModifyApplication> modifyApps = studentModifyApplicationDAO.findPending();
        pendingList.addAll(modifyApps);

        req.setAttribute("pendingList", pendingList);
        req.getRequestDispatcher("/admin/approval-list.jsp").forward(req, resp);
    }
}