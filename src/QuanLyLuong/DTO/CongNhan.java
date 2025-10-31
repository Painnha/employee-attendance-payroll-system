/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package QuanLyLuong.DTO;

import java.util.Date;
import java.util.Objects;

/**
 *
 * @author Admin
 */
public class CongNhan {

    private String maCN;
    private String tenCN;
    private String CMND;
    private String ngaySinh;
    private String gioiTinh;
    private String diaChi;
    private String sDT;
    private String luongcb;
    private String phuCap;
    private byte[] picture;

    public CongNhan() {
    }

    public CongNhan(String maCN, String tenCN, String CMND, String ngaySinh, String gioiTinh, String diaChi, String sDT, String luongcb, String phuCap, byte[] picture) {
        this.maCN = maCN;
        this.tenCN = tenCN;
        this.CMND = CMND;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.diaChi = diaChi;
        this.sDT = sDT;
        this.luongcb = luongcb;
        this.phuCap = phuCap;
        this.picture = picture;
    }

    public String getMaCN() {
        return maCN;
    }

    public String getTenCN() {
        return tenCN;
    }

    public String getCMND() {
        return CMND;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public String getsDT() {
        return sDT;
    }

    public String getLuongcb() {
        return luongcb;
    }

    public String getPhuCap() {
        return phuCap;
    }

    public byte[] getPicture() {
        return picture;
    }

    public void setMaCN(String maCN) {
        this.maCN = maCN;
    }

    public void setTenCN(String tenCN) {
        this.tenCN = tenCN;
    }

    public void setCMND(String CMND) {
        this.CMND = CMND;
    }

    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public void setsDT(String sDT) {
        this.sDT = sDT;
    }

    public void setLuongcb(String luongcb) {
        this.luongcb = luongcb;
    }

    public void setPhuCap(String phuCap) {
        this.phuCap = phuCap;
    }

    public void setPicture(byte[] picture) {
        this.picture = picture;
    }

}
