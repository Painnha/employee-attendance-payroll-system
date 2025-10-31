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
public class ChamCong_Bus {

    public boolean checkTxt(String soluonghoanthanh, String sotienglamviec, Date ngayCham) {
        boolean a = false;
        if (soluonghoanthanh.trim().equals("")) {
            new MyDialog("Hãy nhập số lượng hoàn thành!", MyDialog.ERROR_DIALOG);
            return true;
        }
        if (sotienglamviec.trim().equals("")) {
            new MyDialog("Hãy nhập số tiếng làm việc!", MyDialog.ERROR_DIALOG);
            return true;
        }

        if (ngayCham.equals("")) {
            new MyDialog("Hãy nhập ngày chấm!", MyDialog.ERROR_DIALOG);
            return true;
        }

        Pattern pattern = Pattern.compile("^[0-9]{1,100}$");
        if (!pattern.matcher(soluonghoanthanh).matches()) {
            new MyDialog("Hãy nhập số lượng hoàn thành hợp lệ!", MyDialog.ERROR_DIALOG);
            return true;
        }
        if (!pattern.matcher(sotienglamviec).matches()) {
            new MyDialog("Hãy nhập số tiếng làm việc hợp lệ!", MyDialog.ERROR_DIALOG);
            return true;
        }

        return a;
    }

}
