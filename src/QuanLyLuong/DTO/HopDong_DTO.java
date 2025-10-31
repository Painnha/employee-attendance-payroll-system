/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package QuanLyLuong.DTO;

/**
 *
 * @author ntant
 */
public class HopDong_DTO {

    private String maHopDong;
    private String tenKhachHang;
    private String maNhanVien;
    private String tenNhanVien;
    private String maSanPham;
    private String tenSanPham;
    private String ngayLap;
    private String ngayThanhLy;
    private float giaTri;

    public HopDong_DTO(String maHopDong, String tenKhachHang, String maNhanVien, String tenNhanVien, String maSanPham, String tenSanPham, String ngayLap, String ngayThanhLy, float giaTri) {
        this.maHopDong = maHopDong;
        this.tenKhachHang = tenKhachHang;
        this.maNhanVien = maNhanVien;
        this.tenNhanVien = tenNhanVien;
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.ngayLap = ngayLap;
        this.ngayThanhLy = ngayThanhLy;
        this.giaTri = giaTri;
    }

    public HopDong_DTO() {
    }

    public String getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public String getMaHopDong() {
        return maHopDong;
    }

    public void setMaHopDong(String maHopDong) {
        this.maHopDong = maHopDong;
    }

    public String getTenKhachHang() {
        return tenKhachHang;
    }

    public void setTenKhachHang(String tenKhachHang) {
        this.tenKhachHang = tenKhachHang;
    }

    public String getMaNhanVien() {
        return maNhanVien;
    }

    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }

    public String getTenNhanVien() {
        return tenNhanVien;
    }

    public void setTenNhanVien(String tenNhanVien) {
        this.tenNhanVien = tenNhanVien;
    }

    public String getNgayLap() {
        return ngayLap;
    }

    public void setNgayLap(String ngayLap) {
        this.ngayLap = ngayLap;
    }

    public String getNgayThanhLy() {
        return ngayThanhLy;
    }

    public void setNgayThanhLy(String ngayThanhLy) {
        this.ngayThanhLy = ngayThanhLy;
    }

    public float getGiaTri() {
        return giaTri;
    }

    public void setGiaTri(float giaTri) {
        this.giaTri = giaTri;
    }

}
