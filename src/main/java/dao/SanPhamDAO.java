package dao;

import context.DbContext;
import model.SanPham;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SanPhamDAO {
    
    public List<SanPham> get6SanPhamKhuyenMai() {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT TOP 6 * FROM SanPham WHERE KhuyenMai = 1 ORDER BY DonGia ASC";
        
        try (Connection conn = new DbContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                SanPham sp = new SanPham();
                sp.setMaSP(rs.getString("MaSP"));
                sp.setTenSP(rs.getString("TenSP"));
                sp.setDonGia(rs.getDouble("DonGia"));
                sp.setHinh(rs.getString("Hinh"));
                sp.setMaLoai(rs.getString("MaLoai"));
                sp.setNgayCapNhat(rs.getDate("NgayCapNhat"));
                sp.setKhuyenMai(rs.getBoolean("KhuyenMai"));
                list.add(sp);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.toString());
        }
        
        return list;
    }
    
    public List<SanPham> getSanPhamByMaLoai(String maLoai) {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT * FROM SanPham WHERE MaLoai = ?";
        
        try (Connection conn = new DbContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, maLoai);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    SanPham sp = new SanPham();
                    sp.setMaSP(rs.getString("MaSP"));
                    sp.setTenSP(rs.getString("TenSP"));
                    sp.setDonGia(rs.getDouble("DonGia"));
                    sp.setHinh(rs.getString("Hinh"));
                    sp.setMaLoai(rs.getString("MaLoai"));
                    sp.setNgayCapNhat(rs.getDate("NgayCapNhat"));
                    sp.setKhuyenMai(rs.getBoolean("KhuyenMai"));
                    list.add(sp);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.toString());
        }
        
        return list;
    }
    
    public int countSanPhamByMaLoai(String maLoai) {
        String sql = "SELECT COUNT(*) FROM SanPham WHERE MaLoai = ?";
        
        try (Connection conn = new DbContext().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, maLoai);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.toString());
        }
        
        return 0;
    }
}

