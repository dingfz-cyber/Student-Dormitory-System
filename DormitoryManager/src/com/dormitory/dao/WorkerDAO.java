package com.dormitory.dao;

import com.dormitory.model.Worker;
import com.dormitory.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WorkerDAO {

    public List<Worker> findAll() {
        List<Worker> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT * FROM workers WHERE status = 1 ORDER BY id";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Worker w = new Worker();
                w.setId(rs.getInt("id"));
                w.setWorkerNo(rs.getString("worker_no"));
                w.setName(rs.getString("name"));
                w.setPhone(rs.getString("phone"));
                w.setStatus(rs.getInt("status"));
                list.add(w);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }
}