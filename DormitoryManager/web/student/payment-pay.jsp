<%--
  Created by IntelliJ IDEA.
  User: 丁福珍
  Date: 2026/3/26
  Time: 16:25
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.dormitory.model.Payment" %>
<%@ page import="com.dormitory.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"student".equals(user.getRole())) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    Payment payment = (Payment) request.getAttribute("payment");
    if (payment == null) {
        response.sendRedirect(request.getContextPath() + "/student/payment");
        return;
    }
%>
<html>
<head>
    <title>在线缴费</title>
    <style>
        body { font-family: 'Microsoft YaHei', sans-serif; margin: 20px; background-color: #f5f5f5; }
        .container { max-width: 500px; margin: 0 auto; background: white; padding: 30px; border-radius: 8px; text-align: center; }
        h1 { color: #333; border-bottom: 2px solid #FF9800; padding-bottom: 10px; }
        .amount { font-size: 28px; color: #FF9800; font-weight: bold; margin: 20px 0; }
        .qr-code { margin: 30px 0; padding: 20px; background: #f9f9f9; border-radius: 8px; }
        .qr-code img { width: 200px; height: 200px; }
        .payment-methods { display: flex; justify-content: center; gap: 20px; margin: 20px 0; }
        .method { cursor: pointer; padding: 10px 20px; border: 1px solid #ddd; border-radius: 8px; }
        .method.selected { border-color: #FF9800; background: #FFF3E0; }
        .btn-pay { background: #FF9800; color: white; padding: 12px 30px; border: none; border-radius: 4px; cursor: pointer; font-size: 16px; margin-top: 20px; }
        .btn-pay:hover { background: #f57c00; }
        .back { display: inline-block; margin-bottom: 20px; color: #666; text-decoration: none; }
        .info { background: #e3f2fd; padding: 15px; border-radius: 8px; margin-bottom: 20px; text-align: left; }
    </style>
</head>
<body>
<div class="container">
    <a href="${pageContext.request.contextPath}/student/payment" class="back">← 返回缴费列表</a>
    <h1>在线缴费</h1>

    <div class="info">
        <strong>缴费信息：</strong><br>
        类型：<%= payment.getPaymentType() %><br>
        金额：<span class="amount">¥<%= payment.getAmount() %></span>
    </div>

    <div class="payment-methods">
        <div class="method" id="method-wechat" onclick="selectMethod('wechat')">
            <img src="https://img.icons8.com/color/48/wechat.png" width="40"><br>
            微信支付
        </div>
        <div class="method" id="method-alipay" onclick="selectMethod('alipay')">
            <img src="https://img.icons8.com/color/48/alipay.png" width="40"><br>
            支付宝
        </div>
    </div>

    <div class="qr-code" id="qr-wechat" style="display: none;">
        <p>微信扫码支付</p>
        <img src="https://api.qrserver.com/v1/create-qr-code/?size=200x200&data=https://pay.weixin.qq.com/example" alt="微信支付二维码">
        <p style="font-size: 12px; color: #999;">请使用微信扫描二维码完成支付</p>
    </div>

    <div class="qr-code" id="qr-alipay" style="display: none;">
        <p>支付宝扫码支付</p>
        <img src="https://api.qrserver.com/v1/create-qr-code/?size=200x200&data=https://qr.alipay.com/example" alt="支付宝支付二维码">
        <p style="font-size: 12px; color: #999;">请使用支付宝扫描二维码完成支付</p>
    </div>

    <form id="payForm" action="${pageContext.request.contextPath}/student/payment-pay" method="post">
        <input type="hidden" name="paymentId" value="<%= payment.getId() %>">
        <input type="hidden" name="payMethod" id="payMethod" value="">
        <button type="button" class="btn-pay" onclick="submitPay()">确认支付</button>
    </form>
</div>

<script>
    var selectedMethod = '';

    function selectMethod(method) {
        selectedMethod = method;
        document.getElementById('payMethod').value = method;

        // 样式切换
        document.getElementById('method-wechat').classList.remove('selected');
        document.getElementById('method-alipay').classList.remove('selected');
        document.getElementById('method-' + method).classList.add('selected');

        // 二维码切换
        document.getElementById('qr-wechat').style.display = method === 'wechat' ? 'block' : 'none';
        document.getElementById('qr-alipay').style.display = method === 'alipay' ? 'block' : 'none';
    }

    function submitPay() {
        if (!selectedMethod) {
            alert('请选择支付方式');
            return;
        }
        if (confirm('确认支付 ¥<%= payment.getAmount() %> 元？')) {
            document.getElementById('payForm').submit();
        }
    }
</script>
</body>
</html>
