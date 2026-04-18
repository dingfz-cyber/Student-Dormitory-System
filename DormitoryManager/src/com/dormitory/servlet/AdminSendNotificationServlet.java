package com.dormitory.servlet;

import com.dormitory.dao.PaymentDAO;
import com.dormitory.dao.PaymentNotificationDAO;
import com.dormitory.model.Payment;
import com.dormitory.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/send-notification")
public class AdminSendNotificationServlet extends HttpServlet {
    private PaymentDAO paymentDAO = new PaymentDAO();
    private PaymentNotificationDAO notificationDAO = new PaymentNotificationDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        // 获取所有未缴费记录
        List<Payment> unpaidList = paymentDAO.findUnpaid();
        int count = 0;
        for (Payment payment : unpaidList) {
            String content = "请及时缴纳" + payment.getPaymentType() + " " + payment.getAmount() + "元";
            boolean success = notificationDAO.add(payment.getStudentId(), payment.getId(), content);
            if (success) count++;
        }

        resp.sendRedirect(req.getContextPath() + "/admin/payment-list?msg=notify_" + count);
    }
}