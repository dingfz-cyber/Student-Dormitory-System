package com.dormitory.servlet;

import com.dormitory.dao.MessageDAO;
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

@WebServlet("/user/message")
public class UserMessageServlet extends HttpServlet {
    private MessageDAO messageDAO = new MessageDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null || (!"student".equals(user.getRole()) && !"worker".equals(user.getRole()))) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        List<Message> messageList = messageDAO.findByUserId(user.getId());
        int unreadCount = messageDAO.countUnread(user.getId());

        req.setAttribute("messageList", messageList);
        req.setAttribute("unreadCount", unreadCount);
        req.getRequestDispatcher("/user/message-list.jsp").forward(req, resp);
    }
}