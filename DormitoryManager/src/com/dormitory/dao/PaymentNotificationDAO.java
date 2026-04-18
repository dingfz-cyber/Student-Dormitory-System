package com.dormitory.dao;

import com.dormitory.util.DBUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class PaymentNotificationDAO {

    public boolean add(int studentId, int paymentId, String content) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean success = false;
        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO payment_notifications (student_id, payment_id, content, status) VALUES (?, ?, ?, 0)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, studentId);
            pstmt.setInt(2, paymentId);
            pstmt.setString(3, content);
            success = pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, pstmt, conn);
        }
        return success;
    }
}