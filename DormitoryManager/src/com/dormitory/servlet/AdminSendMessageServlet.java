package com.dormitory.servlet;

import com.dormitory.dao.MessageDAO;
import com.dormitory.dao.UserDAO;
import com.dormitory.model.Message;
import com.dormitory.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/send-message")
public class AdminSendMessageServlet extends HttpServlet {
    private MessageDAO messageDAO = new MessageDAO();
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        // 获取所有用户（学生和维修人员）
        List<User> userList = userDAO.findAllUsers();
        req.setAttribute("userList", userList);
        req.getRequestDispatcher("/admin/send-message.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User admin = (User) session.getAttribute("user");
        if (admin == null || !"admin".equals(admin.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        try {
            req.setCharacterEncoding("UTF-8");

            int userId = Integer.parseInt(req.getParameter("userId"));
            String type = req.getParameter("type");
            String title = req.getParameter("title");
            String content = req.getParameter("content");
            String linkUrl = req.getParameter("linkUrl");

            Message msg = new Message();
            msg.setUserId(userId);
            msg.setType(type);
            msg.setTitle(title);
            msg.setContent(content);
            msg.setLinkUrl(linkUrl);

            boolean success = messageDAO.send(msg);

            if (success) {
                resp.sendRedirect(req.getContextPath() + "/admin/message-list?msg=send_success");
            } else {
                resp.sendRedirect(req.getContextPath() + "/admin/send-message?error=1");
            }
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/admin/send-message?error=1");
        }
    }
}