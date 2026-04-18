package com.dormitory.dao;

import com.dormitory.model.Dormitory;
import com.dormitory.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.dormitory.model.DormitoryStat;

public class DormitoryDAO {

    // 查询所有宿舍
    public List<Dormitory> findAll() {
        List<Dormitory> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM dormitories ORDER BY id";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Dormitory d = new Dormitory();
                d.setId(rs.getInt("id"));
                d.setBuilding(rs.getString("building"));
                d.setRoomNo(rs.getString("room_no"));
                d.setCapacity(rs.getInt("capacity"));
                d.setCurrentCount(rs.getInt("current_count"));
                d.setStatus(rs.getInt("status"));
                list.add(d);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }

    // 根据ID查询宿舍
    public Dormitory findById(int id) {
        Dormitory d = null;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM dormitories WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                d = new Dormitory();
                d.setId(rs.getInt("id"));
                d.setBuilding(rs.getString("building"));
                d.setRoomNo(rs.getString("room_no"));
                d.setCapacity(rs.getInt("capacity"));
                d.setCurrentCount(rs.getInt("current_count"));
                d.setStatus(rs.getInt("status"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return d;
    }

    // 新增宿舍
    public boolean add(Dormitory d) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean success = false;
        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO dormitories (building, room_no, capacity, current_count) VALUES (?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, d.getBuilding());
            pstmt.setString(2, d.getRoomNo());
            pstmt.setInt(3, d.getCapacity());
            pstmt.setInt(4, 0);
            success = pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, pstmt, conn);
        }
        return success;
    }

    // 修改宿舍
    public boolean update(Dormitory d) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean success = false;
        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE dormitories SET building=?, room_no=?, capacity=?, current_count=?, status=? WHERE id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, d.getBuilding());
            pstmt.setString(2, d.getRoomNo());
            pstmt.setInt(3, d.getCapacity());
            pstmt.setInt(4, d.getCurrentCount());
            pstmt.setInt(5, d.getStatus());
            pstmt.setInt(6, d.getId());
            success = pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, pstmt, conn);
        }
        return success;
    }

    // 删除宿舍
    public boolean delete(int id) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean success = false;
        try {
            conn = DBUtil.getConnection();
            String sql = "DELETE FROM dormitories WHERE id = ?";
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
    // 获取宿舍统计列表
    public List<DormitoryStat> getStat() {
        List<DormitoryStat> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT id, building, room_no, capacity, current_count FROM dormitories ORDER BY building, room_no";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                DormitoryStat stat = new DormitoryStat();
                stat.setId(rs.getInt("id"));
                stat.setBuilding(rs.getString("building"));
                stat.setRoomNo(rs.getString("room_no"));
                stat.setCapacity(rs.getInt("capacity"));
                stat.setCurrentCount(rs.getInt("current_count"));
                list.add(stat);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }
}
