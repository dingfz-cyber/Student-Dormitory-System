package com.dormitory.dao;

import com.dormitory.model.Message;
import com.dormitory.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MessageDAO {

    // 发送消息
    public boolean send(Message msg) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean success = false;
        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO messages (user_id, type, title, content, link_url, status) VALUES (?, ?, ?, ?, ?, 0)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, msg.getUserId());
            pstmt.setString(2, msg.getType());
            pstmt.setString(3, msg.getTitle());
            pstmt.setString(4, msg.getContent());
            pstmt.setString(5, msg.getLinkUrl());
            success = pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, pstmt, conn);
        }
        return success;
    }

    // 管理员查询所有消息
    public List<Message> findAll() {
        List<Message> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT m.*, u.username as receiver_name, u.role as receiver_role " +
                    "FROM messages m " +
                    "LEFT JOIN users u ON m.user_id = u.id " +
                    "ORDER BY m.create_time DESC";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(mapMessage(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }

    // 用户查询自己的消息
    public List<Message> findByUserId(int userId) {
        List<Message> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM messages WHERE user_id = ? ORDER BY create_time DESC";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Message m = new Message();
                m.setId(rs.getInt("id"));
                m.setUserId(rs.getInt("user_id"));
                m.setType(rs.getString("type"));
                m.setTitle(rs.getString("title"));
                m.setContent(rs.getString("content"));
                m.setStatus(rs.getInt("status"));
                m.setLinkUrl(rs.getString("link_url"));
                m.setCreateTime(rs.getTimestamp("create_time"));
                list.add(m);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }

    // 查询未读消息数量
    public int countUnread(int userId) {
        int count = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT COUNT(*) FROM messages WHERE user_id = ? AND status = 0";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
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

    // 标记为已读
    public boolean markAsRead(int id) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean success = false;
        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE messages SET status = 1 WHERE id = ?";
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

    private Message mapMessage(ResultSet rs) throws SQLException {
        Message m = new Message();
        m.setId(rs.getInt("id"));
        m.setUserId(rs.getInt("user_id"));
        m.setType(rs.getString("type"));
        m.setTitle(rs.getString("title"));
        m.setContent(rs.getString("content"));
        m.setStatus(rs.getInt("status"));
        m.setLinkUrl(rs.getString("link_url"));
        m.setCreateTime(rs.getTimestamp("create_time"));
        m.setReceiverName(rs.getString("receiver_name"));
        m.setReceiverRole(rs.getString("receiver_role"));
        return m;
    }
}