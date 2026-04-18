package com.dormitory.dao;

import com.dormitory.model.Payment;
import com.dormitory.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import java.math.BigDecimal;

public class PaymentDAO {

    // 查询所有缴费记录
    public List<Payment> findAll() {
        List<Payment> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT p.*, s.name as student_name, s.student_no " +
                    "FROM payments p " +
                    "LEFT JOIN students s ON p.student_id = s.id " +
                    "ORDER BY p.create_time DESC";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(mapPayment(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }

    // 查询未缴费记录
    public List<Payment> findUnpaid() {
        List<Payment> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT p.*, s.name as student_name, s.student_no " +
                    "FROM payments p " +
                    "LEFT JOIN students s ON p.student_id = s.id " +
                    "WHERE p.status = 0 " +
                    "ORDER BY p.create_time DESC";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(mapPayment(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }

    // 根据学生ID查询缴费记录
    public List<Payment> findByStudentId(int studentId) {
        List<Payment> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT p.*, s.name as student_name, s.student_no " +
                    "FROM payments p " +
                    "LEFT JOIN students s ON p.student_id = s.id " +
                    "WHERE p.student_id = ? " +
                    "ORDER BY p.create_time DESC";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, studentId);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(mapPayment(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }

    // 根据ID查询缴费记录
    public Payment findById(int id) {
        Payment p = null;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT p.*, s.name as student_name, s.student_no " +
                    "FROM payments p " +
                    "LEFT JOIN students s ON p.student_id = s.id " +
                    "WHERE p.id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                p = mapPayment(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return p;
    }

    // 标记为已缴费
    public boolean markAsPaid(int id) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean success = false;
        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE payments SET status=1, payment_time=NOW() WHERE id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            success = rows > 0;

            // 打印调试信息
            System.out.println("=== markAsPaid 调试 ===");
            System.out.println("更新 ID: " + id);
            System.out.println("影响行数: " + rows);
            System.out.println("Java 当前时间: " + new java.util.Date());

            // 查询更新后的时间
            PreparedStatement pstmt2 = conn.prepareStatement("SELECT payment_time FROM payments WHERE id = ?");
            pstmt2.setInt(1, id);
            ResultSet rs = pstmt2.executeQuery();
            if (rs.next()) {
                System.out.println("数据库 payment_time: " + rs.getTimestamp("payment_time"));
            }
            rs.close();
            pstmt2.close();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, pstmt, conn);
        }
        return success;
    }

    // 更新支付方式
    public boolean updatePayMethod(int id, String payMethod) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean success = false;
        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE payments SET pay_method=? WHERE id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, payMethod);
            pstmt.setInt(2, id);
            success = pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, pstmt, conn);
        }
        return success;
    }

    // 新增缴费记录
    public boolean add(Payment payment) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean success = false;
        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO payments (student_id, amount, payment_type, status) VALUES (?, ?, ?, 0)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, payment.getStudentId());
            pstmt.setBigDecimal(2, payment.getAmount());
            pstmt.setString(3, payment.getPaymentType());
            success = pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, pstmt, conn);
        }
        return success;
    }

    private Payment mapPayment(ResultSet rs) throws SQLException {
        Payment p = new Payment();
        p.setId(rs.getInt("id"));
        p.setStudentId(rs.getInt("student_id"));
        p.setAmount(rs.getBigDecimal("amount"));
        p.setPaymentType(rs.getString("payment_type"));
        p.setPaymentTime(rs.getTimestamp("payment_time"));
        p.setStatus(rs.getInt("status"));
        p.setPayMethod(rs.getString("pay_method"));
        p.setRemark(rs.getString("remark"));
        p.setCreateTime(rs.getTimestamp("create_time"));
        p.setStudentName(rs.getString("student_name"));
        p.setStudentNo(rs.getString("student_no"));
        return p;
    }
    // 按状态统计缴费数量
    public int countByStatus(int status) {
        int count = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT COUNT(*) FROM payments WHERE status = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, status);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return count;
    }

    // 统计已缴费总金额
    public BigDecimal sumPaidAmount() {
        BigDecimal sum = BigDecimal.ZERO;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT SUM(amount) FROM payments WHERE status = 1";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                sum = rs.getBigDecimal(1) != null ? rs.getBigDecimal(1) : BigDecimal.ZERO;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return sum;
    }
}