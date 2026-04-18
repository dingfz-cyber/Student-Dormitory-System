package com.dormitory.dao;

import com.dormitory.model.StudentModifyApplication;
import com.dormitory.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentModifyApplicationDAO {

    // 查询所有待审批的申请
    public List<StudentModifyApplication> findPending() {
        List<StudentModifyApplication> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT a.*, s.name as student_name, s.student_no " +
                    "FROM student_modify_applications a " +
                    "LEFT JOIN students s ON a.student_id = s.id " +
                    "WHERE a.status = 0 " +
                    "ORDER BY a.apply_time DESC";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                StudentModifyApplication app = new StudentModifyApplication();
                app.setId(rs.getInt("id"));
                app.setStudentId(rs.getInt("student_id"));
                app.setFieldName(rs.getString("field_name"));
                app.setOldValue(rs.getString("old_value"));
                app.setNewValue(rs.getString("new_value"));
                app.setStatus(rs.getInt("status"));
                app.setApplyTime(rs.getTimestamp("apply_time"));
                app.setApproveTime(rs.getTimestamp("approve_time"));
                app.setStudentName(rs.getString("student_name"));
                app.setStudentNo(rs.getString("student_no"));
                list.add(app);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }

    // 审批申请
    public boolean approve(int id, int status) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean success = false;
        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE student_modify_applications SET status=?, approve_time=NOW() WHERE id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, status);
            pstmt.setInt(2, id);
            success = pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, pstmt, conn);
        }
        return success;
    }

    // 根据ID查询申请
    public StudentModifyApplication findById(int id) {
        StudentModifyApplication app = null;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT a.*, s.name as student_name, s.student_no " +
                    "FROM student_modify_applications a " +
                    "LEFT JOIN students s ON a.student_id = s.id " +
                    "WHERE a.id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                app = new StudentModifyApplication();
                app.setId(rs.getInt("id"));
                app.setStudentId(rs.getInt("student_id"));
                app.setFieldName(rs.getString("field_name"));
                app.setOldValue(rs.getString("old_value"));
                app.setNewValue(rs.getString("new_value"));
                app.setStatus(rs.getInt("status"));
                app.setApplyTime(rs.getTimestamp("apply_time"));
                app.setApproveTime(rs.getTimestamp("approve_time"));
                app.setStudentName(rs.getString("student_name"));
                app.setStudentNo(rs.getString("student_no"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return app;
    }
}