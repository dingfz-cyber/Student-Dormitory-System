package com.dormitory.dao;

import com.dormitory.model.DormitoryApplication;
import com.dormitory.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DormitoryApplicationDAO {

    // 查询所有待审批的申请
    public List<DormitoryApplication> findPending() {
        List<DormitoryApplication> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT a.*, s.name as student_name, s.student_no, " +
                    "d.building, d.room_no " +
                    "FROM dormitory_applications a " +
                    "LEFT JOIN students s ON a.student_id = s.id " +
                    "LEFT JOIN dormitories d ON a.target_dorm_id = d.id " +
                    "WHERE a.status = 0 " +
                    "ORDER BY a.apply_time DESC";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                DormitoryApplication app = new DormitoryApplication();
                app.setId(rs.getInt("id"));
                app.setStudentId(rs.getInt("student_id"));
                app.setType(rs.getString("type"));
                app.setTargetDormId(rs.getInt("target_dorm_id"));
                app.setReason(rs.getString("reason"));
                app.setStatus(rs.getInt("status"));
                app.setApplyTime(rs.getTimestamp("apply_time"));
                app.setApproveTime(rs.getTimestamp("approve_time"));
                app.setApproveRemark(rs.getString("approve_remark"));
                app.setStudentName(rs.getString("student_name"));
                app.setStudentNo(rs.getString("student_no"));
                // 设置目标宿舍名称
                String building = rs.getString("building");
                String roomNo = rs.getString("room_no");
                if (building != null && roomNo != null) {
                    app.setTargetDormName(building + "-" + roomNo);
                }
                list.add(app);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }

    // 根据ID查询申请
    public DormitoryApplication findById(int id) {
        DormitoryApplication app = null;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT a.*, s.name as student_name, s.student_no, s.dorm_id as current_dorm_id, " +
                    "d.building, d.room_no " +
                    "FROM dormitory_applications a " +
                    "LEFT JOIN students s ON a.student_id = s.id " +
                    "LEFT JOIN dormitories d ON a.target_dorm_id = d.id " +
                    "WHERE a.id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                app = new DormitoryApplication();
                app.setId(rs.getInt("id"));
                app.setStudentId(rs.getInt("student_id"));
                app.setType(rs.getString("type"));
                app.setTargetDormId(rs.getInt("target_dorm_id"));
                app.setReason(rs.getString("reason"));
                app.setStatus(rs.getInt("status"));
                app.setApplyTime(rs.getTimestamp("apply_time"));
                app.setApproveTime(rs.getTimestamp("approve_time"));
                app.setApproveRemark(rs.getString("approve_remark"));
                app.setStudentName(rs.getString("student_name"));
                app.setStudentNo(rs.getString("student_no"));
                String building = rs.getString("building");
                String roomNo = rs.getString("room_no");
                if (building != null && roomNo != null) {
                    app.setTargetDormName(building + "-" + roomNo);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return app;
    }

    // 审批申请
    public boolean approve(int id, int status, String remark) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean success = false;
        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE dormitory_applications SET status=?, approve_time=NOW(), approve_remark=? WHERE id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, status);
            pstmt.setString(2, remark);
            pstmt.setInt(3, id);
            success = pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, pstmt, conn);
        }
        return success;
    }
}