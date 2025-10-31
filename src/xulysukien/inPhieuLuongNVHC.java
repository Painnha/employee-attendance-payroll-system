/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package xulysukien;
import QuanLyLuong.DTO.TinhLuongNVHC;
import QuanLyLuong.GUI.LuongCN;
import custom.MyDialog;
import java.awt.print.PrinterException;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
/**
 *
 * @author Admin
 */
public class inPhieuLuongNVHC extends javax.swing.JDialog {

   private ArrayList<TinhLuongNVHC> listLuongCN = null;
    private boolean checkNhap = false;
    private String maLuong;
    private String thang;
   
   
   
    public inPhieuLuongNVHC(ArrayList<TinhLuongNVHC> listLuongCN, String maLuong, String thang ) {
    checkNhap = false;
    this.listLuongCN= listLuongCN;
    this.maLuong=maLuong;
    this.thang=thang;
    this.setLocationRelativeTo(null);
     this.setModal(true);
     initComponents();
     showbang();
    }

     public boolean getCheckNhap() {
        return checkNhap;
    }
     
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtPhieuLuong = new javax.swing.JEditorPane();
        btnCLOSE = new javax.swing.JButton();
        btnInPhieu = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Phiếu lương");
        setLocation(new java.awt.Point(500, 100));
        setUndecorated(true);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Arial", 3, 24)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/logooo_1.png"))); // NOI18N
        jLabel1.setText("CÔNG TY POLA");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 290, 40));

        txtPhieuLuong.setEditable(false);
        jScrollPane1.setViewportView(txtPhieuLuong);

        btnCLOSE.setBackground(new java.awt.Color(255, 153, 153));
        btnCLOSE.setText("CLOSE");
        btnCLOSE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCLOSEActionPerformed(evt);
            }
        });

        btnInPhieu.setBackground(new java.awt.Color(153, 255, 153));
        btnInPhieu.setText("IN PHIẾU");
        btnInPhieu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInPhieuActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 477, Short.MAX_VALUE)
            .addComponent(jScrollPane1)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(btnCLOSE, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnInPhieu, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(57, 57, 57))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 489, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCLOSE, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnInPhieu, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
 public void showbang(){
     
    
        txtPhieuLuong.setContentType("text/html");
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        DecimalFormat dcf = new DecimalFormat("###,###,### VND");
        
        
        String
        hd = "<h1 style='text-align:center;'>CHI TIẾT PHIẾU LƯƠNG</h1>";
        hd += "<p> <b> Mã lương</b> &nbsp;&nbsp;&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;" + maLuong + "</p>";
        hd += "<p> <b> Ngày lập</b> &ensp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;" +dtf.format(now)+ "</p>";
              for (TinhLuongNVHC dsl : listLuongCN) {
                  if(maLuong.equals(dsl.getMaLuong())&&thang.equals(dsl.getThangLuong()) ){
        hd += "<p> <b>Mã nhân viên</b> &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;"+ dsl.getMaNV()+"</p>";
        hd += "<p> <b> Tên nhân viên</b> &ensp;&ensp; &nbsp;&nbsp;&nbsp;&nbsp;"+ dsl.getTenNV()+ "</p>";           
        hd += "<div style='text-align:center;'>____________________________________________________________</div>";
       // hd += "<p> <b style='margin-right: 60pt;'> Tháng lương</b> "+dsl.getThang()+"-"+dsl.getNam()+" </p>";  
        hd += "<p> <b > Tháng lương</b>&nbsp;&nbsp;&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&ensp;&ensp;&ensp;&ensp;&ensp;"+ dsl.getThangLuong()+"-"+dsl.getNamLuong()+ "</p>";
        hd += "<p> <b > Lương cơ bản</b>&nbsp;&nbsp;&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&ensp;&ensp;&ensp;&ensp;"+ dsl.getLuongCB() +"</p>";  
        hd += "<p> <b > Phụ cấp</b> &nbsp;&nbsp;&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&ensp; "+dsl.getPhuCap()+" </p>"; 
        hd += "<p> <b> Số lượng ngày công</b> &nbsp;&nbsp;&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&ensp; &nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp; "+dsl.getTongNgayCong()+" </p>"; 
        hd += "<p> <b> Số lượng ngày tăng ca:</b> &nbsp;&nbsp;&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&ensp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp; "+dsl.getNgayTangca()+" </p>"; 
        hd += "<p> <b> Số lượng ngày nghỉ có phép:</b> &nbsp;&nbsp;&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp; "+dsl.getNgayNghicophep()+" </p>"; 
        hd += "<p> <b> Số lượng ngày nghỉ không phép:</b> &nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; "+dsl.getNgayNghikhpngphep()+" </p>";
        hd += "<p> <i><u><b > Thực lãnh</b></u></i>&nbsp;&nbsp;&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp; "+dcf.format(dsl.getThucLanh())+" </p>"; 
                 break; }
              }
        hd += "<div style='text-align:center;'>____________________________________________________________</div>";
        hd += "<p ><b>  &emsp; &emsp; &emsp; Người lập phiếu</b><b > &nbsp;&nbsp;&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp; &nbsp;Người lãnh lương</b></p> " ; 

        txtPhieuLuong.setText(hd);
 
 }
    private void btnCLOSEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCLOSEActionPerformed
    inPhieuLuongNVHC.this.dispose();
                                    
    }//GEN-LAST:event_btnCLOSEActionPerformed

    private void btnInPhieuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInPhieuActionPerformed
  try {
            txtPhieuLuong.print();
        } catch (PrinterException e) {
        }
        this.dispose();
    }//GEN-LAST:event_btnInPhieuActionPerformed

  
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCLOSE;
    private javax.swing.JButton btnInPhieu;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JEditorPane txtPhieuLuong;
    // End of variables declaration//GEN-END:variables
}
