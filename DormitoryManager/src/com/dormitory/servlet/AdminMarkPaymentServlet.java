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
import java.time.LocalDate;

@WebServlet("/admin/mark-payment")
public class AdminMarkPaymentServlet extends HttpServlet {
    private PaymentDAO paymentDAO = new PaymentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        int paymentId = Integer.parseInt(req.getParameter("id"));
        boolean success = paymentDAO.markAsPaid(paymentId);

        if (success) {
            resp.sendRedirect(req.getContextPath() + "/admin/payment-list?msg=success");
        } else {
            resp.sendRedirect(req.getContextPath() + "/admin/payment-list?error=1");
        }
    }
}