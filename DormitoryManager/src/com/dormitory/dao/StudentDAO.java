package com.dormitory.dao;

import com.dormitory.model.Student;
import com.dormitory.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public List<Student> findAll() {
        List<Student> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT s.*, d.building, d.room_no FROM students s LEFT JOIN dormitories d ON s.dorm_id = d.id ORDER BY s.id DESC";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Student s = new Student();
                s.setId(rs.getInt("id"));
                s.setStudentNo(rs.getString("student_no"));
                s.setName(rs.getString("name"));
                s.setGender(rs.getString("gender"));
                s.setPhone(rs.getString("phone"));
                s.setDormId(rs.getInt("dorm_id"));
                s.setStatus(rs.getInt("status"));
                s.setCreateTime(rs.getTimestamp("create_time"));
                // 设置宿舍名称
                String building = rs.getString("building");
                String roomNo = rs.getString("room_no");
                if (building != null && roomNo != null && s.getDormId() > 0) {
                    s.setDormName(building + "-" + roomNo);
                } else {
                    s.setDormName("未分配");
                }
                list.add(s);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }

    public Student findById(int id) {
        Student s = null;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT s.*, d.building, d.room_no FROM students s LEFT JOIN dormitories d ON s.dorm_id = d.id WHERE s.id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                s = new Student();
                s.setId(rs.getInt("id"));
                s.setStudentNo(rs.getString("student_no"));
                s.setName(rs.getString("name"));
                s.setGender(rs.getString("gender"));
                s.setPhone(rs.getString("phone"));
                s.setDormId(rs.getInt("dorm_id"));
                s.setStatus(rs.getInt("status"));
                s.setCreateTime(rs.getTimestamp("create_time"));
                String building = rs.getString("building");
                String roomNo = rs.getString("room_no");
                if (building != null && roomNo != null && s.getDormId() > 0) {
                    s.setDormName(building + "-" + roomNo);
                } else {
                    s.setDormName("未分配");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return s;
    }

    public boolean add(Student s) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean success = false;
        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO students (student_no, name, gender, phone, dorm_id) VALUES (?, ?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, s.getStudentNo());
            pstmt.setString(2, s.getName());
            pstmt.setString(3, s.getGender());
            pstmt.setString(4, s.getPhone());
            pstmt.setInt(5, s.getDormId());
            success = pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, pstmt, conn);
        }
        return success;
    }

    public boolean update(Student s) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean success = false;
        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE students SET student_no=?, name=?, gender=?, phone=?, dorm_id=?, status=? WHERE id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, s.getStudentNo());
            pstmt.setString(2, s.getName());
            pstmt.setString(3, s.getGender());
            pstmt.setString(4, s.getPhone());
            pstmt.setInt(5, s.getDormId());
            pstmt.setInt(6, s.getStatus());
            pstmt.setInt(7, s.getId());
            success = pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, pstmt, conn);
        }
        return success;
    }

    public boolean delete(int id) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean success = false;
        try {
            conn = DBUtil.getConnection();
            String sql = "DELETE FROM students WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            success = pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, pstmt, conn);
        }
        return success;
    }
    // 统计学生总数
    public int count() {
        int count = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT COUNT(*) FROM students";
            pstmt = conn.prepareStatement(sql);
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

    // 按状态统计学生
    public int countByStatus(int status) {
        int count = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT COUNT(*) FROM students WHERE status = ?";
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
    // 根据宿舍ID查询学生（排除指定学生ID）
    public List<Student> findByDormId(int dormId, int excludeStudentId) {
        List<Student> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM students WHERE dorm_id = ? AND id != ? AND status = 1 ORDER BY id";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, dormId);
            pstmt.setInt(2, excludeStudentId);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Student s = new Student();
                s.setId(rs.getInt("id"));
                s.setStudentNo(rs.getString("student_no"));
                s.setName(rs.getString("name"));
                s.setGender(rs.getString("gender"));
                s.setPhone(rs.getString("phone"));
                s.setDormId(rs.getInt("dorm_id"));
                s.setStatus(rs.getInt("status"));
                list.add(s);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }
}