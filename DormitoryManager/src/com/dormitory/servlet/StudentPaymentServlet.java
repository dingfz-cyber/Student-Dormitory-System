package com.dormitory.servlet;

import com.dormitory.dao.PaymentDAO;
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

@WebServlet("/student/payment")
public class StudentPaymentServlet extends HttpServlet {
    private PaymentDAO paymentDAO = new PaymentDAO();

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
        if ("pay".equals(action)) {
            // 跳转到支付页面
            int paymentId = Integer.parseInt(req.getParameter("id"));
            Payment payment = paymentDAO.findById(paymentId);
            req.setAttribute("payment", payment);
            req.getRequestDispatcher("/student/payment-pay.jsp").forward(req, resp);
        } else {
            // 显示缴费列表
            List<Payment> paymentList = paymentDAO.findByStudentId(user.getStudentId());
            req.setAttribute("paymentList", paymentList);
            req.getRequestDispatcher("/student/payment-list.jsp").forward(req, resp);
        }
    }
}