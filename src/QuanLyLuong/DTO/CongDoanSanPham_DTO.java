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
public class CongDoanSanPham_DTO {

    private String maSP;
    private String tenSP;
    private String maCongDoan;
    private String tenCongDoan;
    private double giaCongDoan;
    private int soLuong;
    private int thoiGian1cd;

    public CongDoanSanPham_DTO(String maSP, String tenSP, String maCongDoan, String tenCongDoan, double giaCongDoan, int soLuong, int thoiGian1cd) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.maCongDoan = maCongDoan;
        this.tenCongDoan = tenCongDoan;
        this.giaCongDoan = giaCongDoan;
        this.soLuong = soLuong;
        this.thoiGian1cd = thoiGian1cd;
    }

    public CongDoanSanPham_DTO() {
    }

    public String getMaSP() {
        return maSP;
    }

    public String getTenSP() {
        return tenSP;
    }

    public String getMaCongDoan() {
        return maCongDoan;
    }

    public String getTenCongDoan() {
        return tenCongDoan;
    }

    public double getGiaCongDoan() {
        return giaCongDoan;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public int getThoiGian1cd() {
        return thoiGian1cd;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public void setMaCongDoan(String maCongDoan) {
        this.maCongDoan = maCongDoan;
    }

    public void setTenCongDoan(String tenCongDoan) {
        this.tenCongDoan = tenCongDoan;
    }

    public void setGiaCongDoan(double giaCongDoan) {
        this.giaCongDoan = giaCongDoan;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public void setThoiGian1cd(int thoiGian1cd) {
        this.thoiGian1cd = thoiGian1cd;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 37 * hash + Objects.hashCode(this.maCongDoan);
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
        final CongDoanSanPham_DTO other = (CongDoanSanPham_DTO) obj;
        return Objects.equals(this.maCongDoan, other.maCongDoan);
    }

    @Override
    public String toString() {
        return "CongDoanSanPham_DTO{" + "maSP=" + maSP + ", tenSP=" + tenSP + ", maCongDoan=" + maCongDoan + ", tenCongDoan=" + tenCongDoan + ", giaCongDoan=" + giaCongDoan + ", soLuong=" + soLuong + ", thoiGian1cd=" + thoiGian1cd + '}';
    }

}
