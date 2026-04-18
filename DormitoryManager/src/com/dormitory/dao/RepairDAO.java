package com.dormitory.dao;

import com.dormitory.model.Repair;
import com.dormitory.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RepairDAO {

    // 学生提交报修
    public boolean add(Repair repair) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean success = false;
        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO repairs (student_id, dorm_id, repair_type, description, status) VALUES (?, ?, ?, ?, 0)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, repair.getStudentId());
            pstmt.setInt(2, repair.getDormId());
            pstmt.setString(3, repair.getRepairType());
            pstmt.setString(4, repair.getDescription());
            success = pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, pstmt, conn);
        }
        return success;
    }

    // 学生查看自己的报修单
    public List<Repair> findByStudentId(int studentId) {
        List<Repair> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT r.*, s.name as student_name, s.student_no, d.building, d.room_no, w.name as worker_name, w.phone as worker_phone " +
                    "FROM repairs r " +
                    "LEFT JOIN students s ON r.student_id = s.id " +
                    "LEFT JOIN dormitories d ON r.dorm_id = d.id " +
                    "LEFT JOIN workers w ON r.worker_id = w.id " +
                    "WHERE r.student_id = ? " +
                    "ORDER BY r.apply_time DESC";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, studentId);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(mapRepair(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }

    // 管理员查询所有待派单报修
    public List<Repair> findPending() {
        List<Repair> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT r.*, s.name as student_name, s.student_no, d.building, d.room_no " +
                    "FROM repairs r " +
                    "LEFT JOIN students s ON r.student_id = s.id " +
                    "LEFT JOIN dormitories d ON r.dorm_id = d.id " +
                    "WHERE r.status = 0 " +
                    "ORDER BY r.apply_time DESC";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(mapRepair(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }

    // 管理员查询所有报修（用于列表）
    public List<Repair> findAll() {
        List<Repair> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT r.*, s.name as student_name, s.student_no, d.building, d.room_no, w.name as worker_name, w.phone as worker_phone " +
                    "FROM repairs r " +
                    "LEFT JOIN students s ON r.student_id = s.id " +
                    "LEFT JOIN dormitories d ON r.dorm_id = d.id " +
                    "LEFT JOIN workers w ON r.worker_id = w.id " +
                    "ORDER BY r.apply_time DESC";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            System.out.println("=== 查询报修记录 ===");
            int count = 0;
            while (rs.next()) {
                count++;
                System.out.println("找到报修记录: id=" + rs.getInt("id") + ", student_id=" + rs.getInt("student_id"));
                list.add(mapRepair(rs));
            }
            System.out.println("总共找到 " + count + " 条报修记录");
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }

    // 维修人员查看分配给我的报修单
    public List<Repair> findByWorkerId(int workerId) {
        List<Repair> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT r.*, s.name as student_name, s.student_no, d.building, d.room_no " +
                    "FROM repairs r " +
                    "LEFT JOIN students s ON r.student_id = s.id " +
                    "LEFT JOIN dormitories d ON r.dorm_id = d.id " +
                    "WHERE r.worker_id = ? AND r.status < 3 " +
                    "ORDER BY r.apply_time DESC";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, workerId);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(mapRepair(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }

    // 管理员派单
    public boolean assign(int repairId, int workerId) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean success = false;
        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE repairs SET worker_id=?, status=1 WHERE id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, workerId);
            pstmt.setInt(2, repairId);
            success = pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, pstmt, conn);
        }
        return success;
    }

    // 维修人员更新进度
    public boolean updateStatus(int repairId, int status) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean success = false;
        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE repairs SET status=? WHERE id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, status);
            pstmt.setInt(2, repairId);
            success = pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, pstmt, conn);
        }
        return success;
    }

    // 根据ID查询报修
    public Repair findById(int id) {
        Repair repair = null;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT r.*, s.name as student_name, s.student_no, d.building, d.room_no, w.name as worker_name, w.phone as worker_phone " +
                    "FROM repairs r " +
                    "LEFT JOIN students s ON r.student_id = s.id " +
                    "LEFT JOIN dormitories d ON r.dorm_id = d.id " +
                    "LEFT JOIN workers w ON r.worker_id = w.id " +
                    "WHERE r.id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                repair = mapRepair(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return repair;
    }

    private Repair mapRepair(ResultSet rs) throws SQLException {
        Repair r = new Repair();
        r.setId(rs.getInt("id"));
        r.setStudentId(rs.getInt("student_id"));
        r.setDormId(rs.getInt("dorm_id"));
        r.setRepairType(rs.getString("repair_type"));
        r.setDescription(rs.getString("description"));
        r.setStatus(rs.getInt("status"));
        r.setWorkerId(rs.getInt("worker_id"));
        r.setApplyTime(rs.getTimestamp("apply_time"));
        r.setFinishTime(rs.getTimestamp("finish_time"));
        r.setStudentName(rs.getString("student_name"));
        r.setStudentNo(rs.getString("student_no"));
        String building = rs.getString("building");
        String roomNo = rs.getString("room_no");
        if (building != null && roomNo != null) {
            r.setDormName(building + "-" + roomNo);
        }
        // 安全获取 worker_name 和 worker_phone，避免字段不存在时报错
        try {
            r.setWorkerName(rs.getString("worker_name"));
        } catch (SQLException e) {
            r.setWorkerName(null);
        }
        try {
            r.setWorkerPhone(rs.getString("worker_phone"));
        } catch (SQLException e) {
            r.setWorkerPhone(null);
        }
        return r;
    }
    // 按状态统计报修数量
    public int countByStatus(int status) {
        int count = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT COUNT(*) FROM repairs WHERE status = ?";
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
    // 维修人员查看已完成的报修单
    public List<Repair> findCompletedByWorkerId(int workerId) {
        List<Repair> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT r.*, s.name as student_name, s.student_no, d.building, d.room_no " +
                    "FROM repairs r " +
                    "LEFT JOIN students s ON r.student_id = s.id " +
                    "LEFT JOIN dormitories d ON r.dorm_id = d.id " +
                    "WHERE r.worker_id = ? AND r.status = 3 " +
                    "ORDER BY r.finish_time DESC";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, workerId);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(mapRepair(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }
}