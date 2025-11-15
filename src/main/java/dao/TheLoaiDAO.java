package dao;

import context.DbContext;
import model.TheLoai;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TheLoaiDAO {
    
    public List<TheLoai> getAllTheLoai() {
        List<TheLoai> list = new ArrayList<>();
        String sql = "SELECT * FROM TheLoai";
        
        try (Connection conn = new DbContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                TheLoai tl = new TheLoai();
                tl.setMaLoai(rs.getString("MaLoai"));
                tl.setTenLoai(rs.getString("TenLoai"));
                list.add(tl);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.toString());
        }
        
        return list;
    }
    
    public TheLoai getTheLoaiById(String maLoai) {
        String sql = "SELECT * FROM TheLoai WHERE MaLoai = ?";
        
        try (Connection conn = new DbContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, maLoai);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    TheLoai tl = new TheLoai();
                    tl.setMaLoai(rs.getString("MaLoai"));
                    tl.setTenLoai(rs.getString("TenLoai"));
                    return tl;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.toString());
        }
        
        return null;
    }
    
    public TheLoai getTheLoaiByTen(String tenLoai) {
        String sql = "SELECT * FROM TheLoai WHERE TenLoai = ?";
        
        try (Connection conn = new DbContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, tenLoai);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    TheLoai tl = new TheLoai();
                    tl.setMaLoai(rs.getString("MaLoai"));
                    tl.setTenLoai(rs.getString("TenLoai"));
                    return tl;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.toString());
        }
        
        return null;
    }
}

