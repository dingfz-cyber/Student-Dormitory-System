package com.dormitory.servlet;

import com.dormitory.dao.PaymentDAO;
import com.dormitory.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/student/payment-pay")
public class StudentPaymentPayServlet extends HttpServlet {
    private PaymentDAO paymentDAO = new PaymentDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null || !"student".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        int paymentId = Integer.parseInt(req.getParameter("paymentId"));
        String payMethod = req.getParameter("payMethod");

        // 模拟支付成功
        boolean success = paymentDAO.markAsPaid(paymentId);

        if (success) {
            // 更新支付方式
            paymentDAO.updatePayMethod(paymentId, payMethod);
            resp.sendRedirect(req.getContextPath() + "/student/payment?msg=pay_success");
        } else {
            resp.sendRedirect(req.getContextPath() + "/student/payment?error=1");
        }
    }
}
