/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package QuanLyLuong.DTO;

/**
 *
 * @author Admin
 */
public class ChamCongCN_DTO {

    private String maCN;
    private String tenCN;
    private String maChamCong;
    private String tenSP;
    private String tenCongDoan;
    private float donGia;
    private String ngayCham;
    private String caLam;
    private String gioLam;
    private int soLuongHoanThanh;
    private int soTiengLamViec;
    private float luongSanPham;
    private float nangXuat;

    public ChamCongCN_DTO() {
    }

    public ChamCongCN_DTO(String maCN, String tenCN, String maChamCong, String tenSP, String tenCongDoan, float donGia, String ngayCham, String caLam, String gioLam, int soLuongHoanThanh, int soTiengLamViec, float luongSanPham, float nangXuat) {
        this.maCN = maCN;
        this.tenCN = tenCN;
        this.maChamCong = maChamCong;
        this.tenSP = tenSP;
        this.tenCongDoan = tenCongDoan;
        this.donGia = donGia;
        this.ngayCham = ngayCham;
        this.caLam = caLam;
        this.gioLam = gioLam;
        this.soLuongHoanThanh = soLuongHoanThanh;
        this.soTiengLamViec = soTiengLamViec;
        this.luongSanPham = luongSanPham;
        this.nangXuat = nangXuat;
    }

    public String getMaCN() {
        return maCN;
    }

    public String getTenCN() {
        return tenCN;
    }

    public String getMaChamCong() {
        return maChamCong;
    }

    public String getTenSP() {
        return tenSP;
    }

    public String getTenCongDoan() {
        return tenCongDoan;
    }

    public float getDonGia() {
        return donGia;
    }

    public String getNgayCham() {
        return ngayCham;
    }

    public String getCaLam() {
        return caLam;
    }

    public String getGioLam() {
        return gioLam;
    }

    public int getSoLuongHoanThanh() {
        return soLuongHoanThanh;
    }

    public int getSoTiengLamViec() {
        return soTiengLamViec;
    }

    public float getLuongSanPham() {
        return luongSanPham;
    }

    public float getNangXuat() {
        return nangXuat;
    }

    public void setMaCN(String maCN) {
        this.maCN = maCN;
    }

    public void setTenCN(String tenCN) {
        this.tenCN = tenCN;
    }

    public void setMaChamCong(String maChamCong) {
        this.maChamCong = maChamCong;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public void setTenCongDoan(String tenCongDoan) {
        this.tenCongDoan = tenCongDoan;
    }

    public void setDonGia(float donGia) {
        this.donGia = donGia;
    }

    public void setNgayCham(String ngayCham) {
        this.ngayCham = ngayCham;
    }

    public void setCaLam(String caLam) {
        this.caLam = caLam;
    }

    public void setGioLam(String gioLam) {
        this.gioLam = gioLam;
    }

    public void setSoLuongHoanThanh(int soLuongHoanThanh) {
        this.soLuongHoanThanh = soLuongHoanThanh;
    }

    public void setSoTiengLamViec(int soTiengLamViec) {
        this.soTiengLamViec = soTiengLamViec;
    }

    public void setLuongSanPham(float luongSanPham) {
        this.luongSanPham = luongSanPham;
    }

    public void setNangXuat(float nangXuat) {
        this.nangXuat = nangXuat;
    }

}
