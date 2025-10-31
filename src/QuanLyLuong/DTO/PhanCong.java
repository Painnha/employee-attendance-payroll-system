/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package QuanLyLuong.DTO;

/**
 *
 * @author Admin
 */
public class PhanCong {

    private String maCN;
    private String tenCN;
    private String maPC;
    private String maSP;
    private String tenCongDoan;
    private String maCongDoan;
    private int soLuong;
    private String tenSanPham;

    public PhanCong() {
    }

    public PhanCong(String maCN, String tenCN, String maPC, String maSP, String tenCongDoan, String maCongDoan, int soLuong, String tenSanPham) {
        this.maCN = maCN;
        this.tenCN = tenCN;
        this.maPC = maPC;
        this.maSP = maSP;
        this.tenCongDoan = tenCongDoan;
        this.maCongDoan = maCongDoan;
        this.soLuong = soLuong;
        this.tenSanPham = tenSanPham;
    }

    public String getMaSP() {
        return maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public String getMaPC() {
        return maPC;
    }

    public void setMaPC(String maPC) {
        this.maPC = maPC;
    }

    public String getMaCongDoan() {
        return maCongDoan;
    }

    public void setMaCongDoan(String maCongDoan) {
        this.maCongDoan = maCongDoan;
    }

    public String getMaCN() {
        return maCN;
    }

    public String getTenCN() {
        return tenCN;
    }

    public String getTenCongDoan() {
        return tenCongDoan;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setMaCN(String maCN) {
        this.maCN = maCN;
    }

    public void setTenCN(String tenCN) {
        this.tenCN = tenCN;
    }

    public void setTenCongDoan(String tenCongDoan) {
        this.tenCongDoan = tenCongDoan;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

}
