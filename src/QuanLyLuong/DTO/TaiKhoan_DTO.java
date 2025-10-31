/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package QuanLyLuong.DTO;

/**
 *
 * @author Admin
 */
public class TaiKhoan_DTO {

    private String tenTK;
    private String matKhau;
    private String tenNVQL;

    public TaiKhoan_DTO() {
    }

    public TaiKhoan_DTO(String tenTK, String matKhau, String tenNVQL) {
        this.tenTK = tenTK;
        this.matKhau = matKhau;
        this.tenNVQL = tenNVQL;
    }

    public String getTenTK() {
        return tenTK;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public String getTenNVQL() {
        return tenNVQL;
    }

    public void setTenTK(String tenTK) {
        this.tenTK = tenTK;
    }

    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }

    public void setTenNVQL(String tenNVQL) {
        this.tenNVQL = tenNVQL;
    }

}
