/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package QuanLyLuong.DTO;

import java.util.Objects;

/**
 *
 * @author ntant
 */
public class NhanVienHanhChinh {

    private String maNV;
    private String tenNV;
    private String CMND;
    private String ngaySinh;
    private String gioiTinh;
    private String diaChi;
    private String sDT;
    private String maPB;
    private String pB;
    private double luongCoBan;
    private float heSoLuong;
    private byte[] picture;

    public NhanVienHanhChinh(String maNV, String tenNV, String CMND, String ngaySinh, String gioiTinh, String diaChi, String sDT, String maPB, String pB, double luongCoBan, float heSoLuong, byte[] picture) {
        this.maNV = maNV;
        this.tenNV = tenNV;
        this.CMND = CMND;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.diaChi = diaChi;
        this.sDT = sDT;
        this.maPB = maPB;
        this.pB = pB;
        this.luongCoBan = luongCoBan;
        this.heSoLuong = heSoLuong;
        this.picture = picture;
    }

    public NhanVienHanhChinh() {
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getTenNV() {
        return tenNV;
    }

    public void setTenNV(String tenNV) {
        this.tenNV = tenNV;
    }

    public String getCMND() {
        return CMND;
    }

    public void setCMND(String CMND) {
        this.CMND = CMND;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getsDT() {
        return sDT;
    }

    public void setsDT(String sDT) {
        this.sDT = sDT;
    }

    public String getMaPB() {
        return maPB;
    }

    public void setMaPB(String maPB) {
        this.maPB = maPB;
    }

    public String getpB() {
        return pB;
    }

    public void setpB(String pB) {
        this.pB = pB;
    }

    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) {
        this.luongCoBan = luongCoBan;
    }

    public float getHeSoLuong() {
        return heSoLuong;
    }

    public void setHeSoLuong(float heSoLuong) {
        this.heSoLuong = heSoLuong;
    }

    public byte[] getImage() {
        return picture;
    }

    public void setPicture(byte[] picture) {
        this.picture = picture;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 37 * hash + Objects.hashCode(this.maNV);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final NhanVienHanhChinh other = (NhanVienHanhChinh) obj;
        return Objects.equals(this.maNV, other.maNV);
    }
}
