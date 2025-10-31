/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package QuanLyLuong.DTO;

/**
 *
 * @author Admin
 */
public class LuongCN_DTO {

    private String maLuong;
    private String maCN;
    private String tenCN;
    private float luongCB;
    private float phuCap;
    private String thang;
    private String nam;
    private float luong;
    private int soLuongCongHoanThanh;
    private float thucLanh;

    public LuongCN_DTO(String maLuong, String maCN, String tenCN, float luongCB, float phuCap, String thang, String nam, float luong, int soLuongCongHoanThanh, float thucLanh) {
        this.maLuong = maLuong;
        this.maCN = maCN;
        this.tenCN = tenCN;
        this.luongCB = luongCB;
        this.phuCap = phuCap;
        this.thang = thang;
        this.nam = nam;
        this.luong = luong;
        this.soLuongCongHoanThanh = soLuongCongHoanThanh;
        this.thucLanh = thucLanh;
    }

    public LuongCN_DTO() {
    }

    public LuongCN_DTO(String string, String string0, String string1, float aFloat, float aFloat0, String string2, String string3, float aFloat1, String string4, int aInt, float aFloat2) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public String getMaLuong() {
        return maLuong;
    }

    public void setMaLuong(String maLuong) {
        this.maLuong = maLuong;
    }

    public String getMaCN() {
        return maCN;
    }

    public void setMaCN(String maCN) {
        this.maCN = maCN;
    }

    public String getTenCN() {
        return tenCN;
    }

    public void setTenCN(String tenCN) {
        this.tenCN = tenCN;
    }

    public float getLuongCB() {
        return luongCB;
    }

    public void setLuongCB(float luongCB) {
        this.luongCB = luongCB;
    }

    public float getPhuCap() {
        return phuCap;
    }

    public void setPhuCap(float phuCap) {
        this.phuCap = phuCap;
    }

    public String getThang() {
        return thang;
    }

    public void setThang(String thang) {
        this.thang = thang;
    }

    public String getNam() {
        return nam;
    }

    public void setNam(String nam) {
        this.nam = nam;
    }

    public float getLuong() {
        return luong;
    }

    public void setLuong(float luong) {
        this.luong = luong;
    }

    public int getSoLuongCongHoanThanh() {
        return soLuongCongHoanThanh;
    }

    public void setSoLuongCongHoanThanh(int soLuongCongHoanThanh) {
        this.soLuongCongHoanThanh = soLuongCongHoanThanh;
    }

    public float getThucLanh() {
        return thucLanh;
    }

    public void setThucLanh(float thucLanh) {
        this.thucLanh = thucLanh;
    }

}
