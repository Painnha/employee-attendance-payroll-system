/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package QuanLyLuong_BUS;

import custom.MyDialog;
import java.util.Date;
import java.util.regex.Pattern;

/**
 *
 * @author Admin
 */
public class NVHC_Bus {

    public boolean checkTxt(String sDT, String diaChi, String hoTen, String CMND, Date ngaySinh, byte[] person_image) {
        boolean a = false;
        if (sDT.trim().equals("")) {
            new MyDialog("Hãy nhập SDT!", MyDialog.ERROR_DIALOG);
            return true;
        }
        if (diaChi.trim().equals("")) {
            new MyDialog("Hãy nhập địa chỉ!", MyDialog.ERROR_DIALOG);
            return true;
        }
        if (hoTen.trim().equals("")) {
            new MyDialog("Hãy nhập họ tên!", MyDialog.ERROR_DIALOG);
            return true;
        }
        if (CMND.trim().equals("")) {
            new MyDialog("Hãy nhập CCCD/CMND!", MyDialog.ERROR_DIALOG);
            return true;
        }
        if (person_image == null) {
            new MyDialog("Hãy thêm ảnh!", MyDialog.ERROR_DIALOG);
            return true;
        }
        if (ngaySinh == null) {
            new MyDialog("Hãy nhập ngày sinh!", MyDialog.ERROR_DIALOG);
            return true;
        }

        Pattern pattern = Pattern.compile("^\\d{10}$");
        if (!pattern.matcher(sDT).matches()) {
            new MyDialog("Hãy nhập số điện thoại hợp lệ!", MyDialog.ERROR_DIALOG);
            return true;
        }

        return a;
    }

}
