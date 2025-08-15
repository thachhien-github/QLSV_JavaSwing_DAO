package model;

import util.JDBCUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SinhVienDAOImpl implements SinhVienDAO {

    @Override
    public void insert(SinhVien sv) {
        String sql = "INSERT INTO SinhVien (ten, tuoi, gioiTinh) VALUES (?, ?, ?)";
        try {
            Connection conn = JDBCUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, sv.getTen());
            ps.setInt(2, sv.getTuoi());
            ps.setString(3, sv.getGioiTinh());
            ps.executeUpdate();
            ps.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(SinhVien sv) {
        String sql = "UPDATE SinhVien SET ten=?, tuoi=?, gioiTinh=? WHERE id=?";
        try {
            Connection conn = JDBCUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, sv.getTen());
            ps.setInt(2, sv.getTuoi());
            ps.setString(3, sv.getGioiTinh());
            ps.setInt(4, sv.getId());
            ps.executeUpdate();
            ps.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM SinhVien WHERE id=?";
        try {
            Connection conn = JDBCUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public SinhVien getById(int id) {
        String sql = "SELECT * FROM SinhVien WHERE id=?";
        SinhVien sv = null;
        try {
            Connection conn = JDBCUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                sv = new SinhVien(
                        rs.getInt("id"),
                        rs.getString("ten"),
                        rs.getInt("tuoi"),
                        rs.getString("gioiTinh")
                );
            }
            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sv;
    }

    @Override
    public List<SinhVien> getAll() {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM SinhVien";
        try {
            Connection conn = JDBCUtil.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                list.add(new SinhVien(
                        rs.getInt("id"),
                        rs.getString("ten"),
                        rs.getInt("tuoi"),
                        rs.getString("gioiTinh")
                ));
            }
            rs.close();
            st.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<SinhVien> searchByName(String keyword) {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM SinhVien WHERE ten LIKE ?";
        try {
            Connection conn = JDBCUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new SinhVien(
                        rs.getInt("id"),
                        rs.getString("ten"),
                        rs.getInt("tuoi"),
                        rs.getString("gioiTinh")
                ));
            }
            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
}
