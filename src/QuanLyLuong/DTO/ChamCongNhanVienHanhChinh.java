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
public class ChamCongNhanVienHanhChinh {

    private String maNV;
    private String tenNV;
    private String maCa;
    private String ca;
    private String gioLam;
    private String luongTheoCa;
    private String ngayCham;
    private String trangThai;

    public ChamCongNhanVienHanhChinh(String maNV, String tenNV, String maCa, String ca, String gioLam, String luongTheoCa, String ngayCham, String trangThai) {
        this.maNV = maNV;
        this.tenNV = tenNV;
        this.maCa = maCa;
        this.ca = ca;
        this.gioLam = gioLam;
        this.luongTheoCa = luongTheoCa;
        this.ngayCham = ngayCham;
        this.trangThai = trangThai;
    }

    public ChamCongNhanVienHanhChinh() {
    }

    public String getNgayCham() {
        return ngayCham;
    }

    public void setNgayCham(String ngayCham) {
        this.ngayCham = ngayCham;
    }

    public String getMaCa() {
        return maCa;
    }

    public void setMaCa(String maCa) {
        this.maCa = maCa;
    }

    public String getCa() {
        return ca;
    }

    public void setCa(String ca) {
        this.ca = ca;
    }

    public String getGioLam() {
        return gioLam;
    }

    public void setGioLam(String gioLam) {
        this.gioLam = gioLam;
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

    public String getLuongTheoCa() {
        return luongTheoCa;
    }

    public void setLuongTheoCa(String luongTheoCa) {
        this.luongTheoCa = luongTheoCa;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

}
