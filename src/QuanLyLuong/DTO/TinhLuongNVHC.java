/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package QuanLyLuong.DTO;

import QuanLyLuong.GUI.LuongNVHC;

/**
 *
 * @author Admin
 */
public class TinhLuongNVHC {

    private String maLuong;
    private String maNV;
    private String tenNV;
    private float luongCB;
    private float hSL;
    private float phuCap;
    private String thangLuong;
    private String namLuong;
    private float tongNgayCong;
    private float ngayTangca;
    private float ngayNghicophep;
    private float ngayNghikhpngphep;
    private float thucLanh;

    public TinhLuongNVHC() {
    }

    public TinhLuongNVHC(String maLuong, String maNV, String tenNV, float luongCB, float hSL, float phuCap, String thangLuong, String namLuong, float tongNgayCong, float ngayTangca, float ngayNghicophep, float ngayNghikhpngphep, float thucLanh) {
        this.maLuong = maLuong;
        this.maNV = maNV;
        this.tenNV = tenNV;
        this.luongCB = luongCB;
        this.hSL = hSL;
        this.phuCap = phuCap;
        this.thangLuong = thangLuong;
        this.namLuong = namLuong;
        this.tongNgayCong = tongNgayCong;
        this.ngayTangca = ngayTangca;
        this.ngayNghicophep = ngayNghicophep;
        this.ngayNghikhpngphep = ngayNghikhpngphep;
        this.thucLanh = thucLanh;
    }

    public String getMaLuong() {
        return maLuong;
    }

    public String getMaNV() {
        return maNV;
    }

    public String getTenNV() {
        return tenNV;
    }

    public float getLuongCB() {
        return luongCB;
    }

    public float gethSL() {
        return hSL;
    }

    public float getPhuCap() {
        return phuCap;
    }

    public String getThangLuong() {
        return thangLuong;
    }

    public String getNamLuong() {
        return namLuong;
    }

    public float getTongNgayCong() {
        return tongNgayCong;
    }

    public float getNgayTangca() {
        return ngayTangca;
    }

    public float getNgayNghicophep() {
        return ngayNghicophep;
    }

    public float getNgayNghikhpngphep() {
        return ngayNghikhpngphep;
    }

    public float getThucLanh() {
        return thucLanh;
    }

    public void setMaLuong(String maLuong) {
        this.maLuong = maLuong;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public void setTenNV(String tenNV) {
        this.tenNV = tenNV;
    }

    public void setLuongCB(float luongCB) {
        this.luongCB = luongCB;
    }

    public void sethSL(float hSL) {
        this.hSL = hSL;
    }

    public void setPhuCap(float phuCap) {
        this.phuCap = phuCap;
    }

    public void setThangLuong(String thangLuong) {
        this.thangLuong = thangLuong;
    }

    public void setNamLuong(String namLuong) {
        this.namLuong = namLuong;
    }

    public void setTongNgayCong(float tongNgayCong) {
        this.tongNgayCong = tongNgayCong;
    }

    public void setNgayTangca(float ngayTangca) {
        this.ngayTangca = ngayTangca;
    }

    public void setNgayNghicophep(float ngayNghicophep) {
        this.ngayNghicophep = ngayNghicophep;
    }

    public void setNgayNghikhpngphep(float ngayNghikhpngphep) {
        this.ngayNghikhpngphep = ngayNghikhpngphep;
    }

    public void setThucLanh(float thucLanh) {
        this.thucLanh = thucLanh;
    }

}
