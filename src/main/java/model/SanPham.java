package model;

import java.io.Serializable;
import java.util.Date;

public class SanPham implements Serializable {
    private String maSP;
    private String tenSP;
    private double donGia;
    private String hinh;
    private String maLoai;
    private Date ngayCapNhat;
    private boolean khuyenMai;
    
    public SanPham() {
    }
    
    public SanPham(String maSP, String tenSP, double donGia, String hinh, String maLoai, Date ngayCapNhat, boolean khuyenMai) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.donGia = donGia;
        this.hinh = hinh;
        this.maLoai = maLoai;
        this.ngayCapNhat = ngayCapNhat;
        this.khuyenMai = khuyenMai;
    }
    
    public String getMaSP() {
        return maSP;
    }
    
    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }
    
    public String getTenSP() {
        return tenSP;
    }
    
    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }
    
    public double getDonGia() {
        return donGia;
    }
    
    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }
    
    public String getHinh() {
        return hinh;
    }
    
    public void setHinh(String hinh) {
        this.hinh = hinh;
    }
    
    public String getMaLoai() {
        return maLoai;
    }
    
    public void setMaLoai(String maLoai) {
        this.maLoai = maLoai;
    }
    
    public Date getNgayCapNhat() {
        return ngayCapNhat;
    }
    
    public void setNgayCapNhat(Date ngayCapNhat) {
        this.ngayCapNhat = ngayCapNhat;
    }
    
    public boolean isKhuyenMai() {
        return khuyenMai;
    }
    
    public void setKhuyenMai(boolean khuyenMai) {
        this.khuyenMai = khuyenMai;
    }
    
    @Override
    public String toString() {
        return "SanPham{" + "maSP=" + maSP + ", tenSP=" + tenSP + ", donGia=" + donGia + ", hinh=" + hinh + ", maLoai=" + maLoai + ", ngayCapNhat=" + ngayCapNhat + ", khuyenMai=" + khuyenMai + '}';
    }
}

