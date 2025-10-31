/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package QuanLyLuong.GUI;

import xulysukien.inPhieuLuongNVHC;
import custom.MyDialog;
import custom.MyTable;
import QuanLyLuong.DTO.NhanVienHanhChinh;
import QuanLyLuong.GUI.CapNhatNVHC;
import QuanLyLuong.DTO.TinhLuongNVHC;
import QuanLyLuongQuanAoPoLa.ConnectSQL;
import custom.XuLyFileExcel;
import java.awt.event.MouseEvent;
import java.sql.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import xulysukien.xemchitietchamcongNVHC;

/**
 *
 * @author Admin
 */
public class LuongNVHC extends javax.swing.JPanel {

    private admin ad = new admin();
    private CapNhatNVHC capnhatNVHC = new CapNhatNVHC();
    private ArrayList<NhanVienHanhChinh> listNhanVien = null;
    private ArrayList<QuanLyLuong.DTO.QLADMIN_DTO> hSo = null;
    String trangThai;
    ConnectSQL cn = new ConnectSQL();
    Connection conn;
    ResultSet rs;

    /**
     * Creates new form ChamCongNVHC
     */
    public LuongNVHC() {
        initComponents();
        show_NhanVien();
        show_Luong();
        getLastMaLuong();
        showphucap();
    }

    public ArrayList<TinhLuongNVHC> tlnvhcList() {
        ArrayList<TinhLuongNVHC> tlnvhcList = new ArrayList<>();
        try {
            conn = cn.getConnection();
            String sql = "select *from TinhLuongNVHC";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            TinhLuongNVHC tlnvhc;
            while (rs.next()) {
                tlnvhc = new TinhLuongNVHC(rs.getString("maLuong"), rs.getString("maNV"), rs.getString("tenNV"), rs.getLong("luongCB"), rs.getLong("hSL"), rs.getLong("phuCap"), rs.getString("thangLuong"), rs.getString("namLuong"), rs.getLong("tongNgayCong"), rs.getLong("ngayTangca"), rs.getLong("ngayNghicophep"), rs.getLong("ngayNghikhongphep"), rs.getLong("thucLanh"));
                tlnvhcList.add(tlnvhc);
            }
        } catch (Exception e) {
        }
        return tlnvhcList;
    }

    public boolean checkMaLuong() {
        PreparedStatement st;
        ResultSet rs;
        boolean maCa_exit = false;
        String maNV = txtMaNVNVHC.getText();
        String thang = cboThang.getSelectedItem().toString();
        String nam = txtNam.getText();

        String query = "select *from TinhLuongNVHC where maLuong = ? or thangLuong=? and namLuong=?";

        try {
            st = ConnectSQL.getConnection().prepareStatement(query);
            st.setString(1, txtMaLuongNVHC.getText());
            st.setString(2, thang);
            st.setString(3, nam);
            rs = st.executeQuery();

            if (rs.next()) {
                maCa_exit = true;
                new MyDialog("Trùng mã lương hoặc đã tính lương nhân viên này", MyDialog.INFO_DIALOG);
            }
        } catch (SQLException ex) {
            Logger.getLogger(LuongNVHC.class.getName()).log(Level.SEVERE, null, ex);
        }
        return maCa_exit;
    }

    public void show_Luong() {
        ArrayList<TinhLuongNVHC> list = tlnvhcList();
        DecimalFormat dcf = new DecimalFormat("###,### VND");
        DefaultTableModel model = (DefaultTableModel) jTableLuongThuclanh.getModel();
        Object[] row = new Object[11];
        for (int i = 0; i < list.size(); i++) {
            row[0] = list.get(i).getMaLuong();
            row[1] = list.get(i).getMaNV();
            row[2] = list.get(i).getTenNV();
            row[3] = list.get(i).getLuongCB();
            row[4] = list.get(i).gethSL();
            row[5] = list.get(i).getPhuCap();
            row[6] = list.get(i).getThangLuong();
            row[7] = list.get(i).getNamLuong();
            row[8] = list.get(i).getTongNgayCong();
            row[9] = list.get(i).getNgayTangca();
            row[10] = dcf.format(list.get(i).getThucLanh());
            model.addRow(row);
        }
    }

    public void show_NhanVien() {
        this.listNhanVien = capnhatNVHC.nvhcList();
        DefaultTableModel model = (DefaultTableModel) jTableNhanVien.getModel();
        Object[] row = new Object[4];
        for (int i = 0; i < listNhanVien.size(); i++) {
            row[0] = listNhanVien.get(i).getMaNV();
            row[1] = listNhanVien.get(i).getTenNV();
            row[2] = listNhanVien.get(i).getLuongCoBan();
            row[3] = listNhanVien.get(i).getHeSoLuong();

            model.addRow(row);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPopupMenu1 = new javax.swing.JPopupMenu();
        xemchitietchamcong = new javax.swing.JMenuItem();
        jSeparator6 = new javax.swing.JPopupMenu.Separator();
        jMenuItemXoa = new javax.swing.JMenuItem();
        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtMaLuongNVHC = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtLuongNVHC = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtMaNVNVHC = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        txtluongCB = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        txtPhucap = new javax.swing.JTextField();
        cboThang = new javax.swing.JComboBox<>();
        txtNam = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        txtHoTenNVHC = new javax.swing.JTextField();
        txtHSL = new javax.swing.JTextField();
        lblngaycong = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        lblngaytangca = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableNhanVien = new MyTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTableLuongThuclanh = new MyTable();
        jPanel5 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        btnLammoi = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        btntinhluong = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        btnXoa = new javax.swing.JLabel();
        jSeparator4 = new javax.swing.JSeparator();
        jLabel11 = new javax.swing.JLabel();
        jSeparator5 = new javax.swing.JSeparator();
        jLabel8 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();

        xemchitietchamcong.setBackground(new java.awt.Color(255, 255, 153));
        xemchitietchamcong.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        xemchitietchamcong.setForeground(new java.awt.Color(255, 51, 51));
        xemchitietchamcong.setText("xem chi tiết");
        xemchitietchamcong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                xemchitietchamcongActionPerformed(evt);
            }
        });
        jPopupMenu1.add(xemchitietchamcong);
        jPopupMenu1.add(jSeparator6);

        jMenuItemXoa.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jMenuItemXoa.setForeground(new java.awt.Color(255, 102, 102));
        jMenuItemXoa.setText("Xóa");
        jMenuItemXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemXoaActionPerformed(evt);
            }
        });
        jPopupMenu1.add(jMenuItemXoa);

        setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 51, 255));
        jLabel1.setText("TÍNH LƯƠNG NVHC");
        jLabel1.setOpaque(true);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thông tin tính lương", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 12), new java.awt.Color(51, 51, 255))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel2.setText("Mã NV");

        jLabel3.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel3.setText("Tháng");

        jSeparator1.setBackground(new java.awt.Color(255, 51, 51));
        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jLabel4.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel4.setText("Tên nhân viên");

        jLabel5.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel5.setText("Mã lương");

        txtMaLuongNVHC.setEnabled(false);
        txtMaLuongNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        jLabel6.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel6.setText("Lương ");

        txtLuongNVHC.setEnabled(false);
        txtLuongNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtLuongNVHC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtLuongNVHCActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel7.setText("Năm");

        txtMaNVNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtMaNVNVHC.setText("NV01");
        txtMaNVNVHC.setEnabled(false);

        jLabel14.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel14.setText("Lương CB");

        txtluongCB.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtluongCB.setEnabled(false);

        jLabel15.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel15.setText("HSL");

        jLabel16.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel16.setText("Phụ cấp");

        txtPhucap.setEnabled(false);
        txtPhucap.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtPhucap.setText("200000");

        cboThang.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        cboThang.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12" }));

        txtNam.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtNam.setText("2022");

        jLabel17.setFont(new java.awt.Font("Arial", 3, 14)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 51, 51));
        jLabel17.setText("Số ngày công:");

        txtHoTenNVHC.setEnabled(false);
        txtHoTenNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        txtHSL.setEnabled(false);
        txtHSL.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        lblngaycong.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblngaycong.setForeground(new java.awt.Color(255, 0, 51));

        jLabel18.setFont(new java.awt.Font("Arial", 3, 14)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(255, 51, 51));
        jLabel18.setText("Số ngày tăng ca:");

        lblngaytangca.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblngaytangca.setForeground(new java.awt.Color(255, 0, 51));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE)
                        .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jLabel15))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtNam)
                    .addComponent(txtHSL)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(cboThang, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtMaNVNVHC, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 79, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel17)
                            .addComponent(jLabel18))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblngaycong, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblngaytangca, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txtMaLuongNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel16)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtPhucap, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtLuongNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtHoTenNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtluongCB)))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtMaNVNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel17)
                            .addComponent(lblngaycong))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(21, 21, 21)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel3)
                                    .addComponent(cboThang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel18)
                                    .addComponent(lblngaytangca)))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtHoTenNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(txtMaLuongNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel16)
                            .addComponent(txtPhucap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel6)
                        .addComponent(txtLuongNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(txtNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel14)
                    .addComponent(txtluongCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel15)
                    .addComponent(txtHSL, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTableNhanVien.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã NV", "Tên NV", "Lương CB", "Hệ số lương"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableNhanVien.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableNhanVienMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTableNhanVien);

        jTableLuongThuclanh.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã lương", "Mã NV", "Tên NV", "Lương CB", "HSL", "Phụ Cấp", "Tháng", "Năm", "Tổng ngày công", "Ngày tăng ca", "Thực lãnh"
            }
        ));
        jTableLuongThuclanh.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableLuongThuclanhMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jTableLuongThuclanhMouseReleased(evt);
            }
        });
        jScrollPane2.setViewportView(jTableLuongThuclanh);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Chức năng", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 12), java.awt.Color.blue)); // NOI18N

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        btnLammoi.setBackground(new java.awt.Color(204, 0, 255));
        btnLammoi.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnLammoi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/reset (1).png"))); // NOI18N
        btnLammoi.setText("Làm mới mã lương");
        btnLammoi.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnLammoiMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnLammoi, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnLammoi, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE)
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        btntinhluong.setBackground(new java.awt.Color(0, 204, 204));
        btntinhluong.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btntinhluong.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/logothem (1).png"))); // NOI18N
        btntinhluong.setText("Tính lương");
        btntinhluong.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btntinhluongMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(btntinhluong, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btntinhluong, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jSeparator2.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator2.setToolTipText("");

        jSeparator3.setOrientation(javax.swing.SwingConstants.VERTICAL);

        btnXoa.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnXoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/xoaaa.png"))); // NOI18N
        btnXoa.setText("Xóa");
        btnXoa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnXoaMouseClicked(evt);
            }
        });

        jSeparator4.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jLabel11.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/in (1).png"))); // NOI18N
        jLabel11.setText("In");
        jLabel11.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel11MouseClicked(evt);
            }
        });

        jSeparator5.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jLabel8.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/excel (1).png"))); // NOI18N
        jLabel8.setText("Xuất file excel");
        jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel8MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator5, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator3)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jSeparator2, javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(btnXoa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jSeparator4, javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addComponent(jSeparator5, javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jLabel12.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(51, 51, 255));
        jLabel12.setText("Bảng tính lương");

        jLabel13.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(51, 51, 255));
        jLabel13.setText("Danh sách nhân viên");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel12)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel13)
                        .addContainerGap(335, Short.MAX_VALUE))
                    .addComponent(jScrollPane1)))
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(0, 1186, Short.MAX_VALUE))
            .addComponent(jScrollPane2)
            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel13)
                        .addGap(3, 3, 3)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(590, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtLuongNVHCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtLuongNVHCActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtLuongNVHCActionPerformed

    private void jTableNhanVienMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableNhanVienMouseClicked
        int i = jTableNhanVien.getSelectedRow();
        TableModel model = jTableNhanVien.getModel();
        txtMaNVNVHC.setText(model.getValueAt(i, 0).toString());
        txtHoTenNVHC.setText(model.getValueAt(i, 1).toString());
        txtluongCB.setText(model.getValueAt(i, 2).toString());
        txtHSL.setText(model.getValueAt(i, 3).toString());


    }//GEN-LAST:event_jTableNhanVienMouseClicked

    private void btntinhluongMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btntinhluongMouseClicked

        if (!checkMaLuong()) {
            if (!checkngaynghi()) {
                String sql = "insert into TinhLuongNVHC(maLuong,maNV,tenNV,luongCB,hSL,phuCap,thangLuong,namLuong,tongNgayCong,ngayTangCa,ngayNghicophep,ngayNghikhongphep,thucLanh) values(?,?,?,?,?,?,?,?,?,?,?,?,?)";
                try {
                    PreparedStatement pst = conn.prepareStatement(sql);
                    pst.setString(1, txtMaLuongNVHC.getText());
                    pst.setString(2, txtMaNVNVHC.getText());
                    pst.setString(3, txtHoTenNVHC.getText());
                    pst.setString(4, txtluongCB.getText());
                    pst.setString(5, txtHSL.getText());
                    pst.setString(6, txtPhucap.getText());
                    String thangLuong;
                    thangLuong = cboThang.getSelectedItem().toString();
                    pst.setString(7, thangLuong);
                    pst.setString(8, txtNam.getText());
                    pst.setString(9, Integer.toString(getTongSoNgayCong()));
                    pst.setString(10, Integer.toString(getTongSoNgayTangca()));
                    pst.setString(11, Integer.toString(getTongSoNgayNghiCoPhep()));
                    pst.setString(12, Integer.toString(getTongSoNgayNghiKhongPhep()));
                    pst.setString(13, Float.toString(tinhLuong()));
                    pst.executeUpdate();
                    DefaultTableModel model = (DefaultTableModel) jTableLuongThuclanh.getModel();
                    model.setRowCount(0);
                    show_Luong();
                    new MyDialog("Tính lương thành công", MyDialog.SUCCESS_DIALOG);

                } catch (SQLException ex) {
                    Logger.getLogger(CapNhatNVHC.class.getName()).log(Level.SEVERE, null, ex);
                }
                txtPhucap.setText("200000");
                //lblngaycong.setText(Integer.toString(getTongSoNgayCong()));
                // lblngaytangca.setText(Integer.toString(getTongSoNgayTangca()));
                //show_ngayCong();
            }
        }


    }//GEN-LAST:event_btntinhluongMouseClicked

    private void jTableLuongThuclanhMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableLuongThuclanhMouseClicked
        int i = jTableLuongThuclanh.getSelectedRow();
        TableModel model = jTableLuongThuclanh.getModel();
        txtMaLuongNVHC.setText(model.getValueAt(i, 0).toString());
        txtMaNVNVHC.setText(model.getValueAt(i, 1).toString());
        txtHoTenNVHC.setText(model.getValueAt(i, 2).toString());
        txtluongCB.setText(model.getValueAt(i, 3).toString());
        txtHSL.setText(model.getValueAt(i, 4).toString());
        txtPhucap.setText(model.getValueAt(i, 5).toString());
        String thangLuong = model.getValueAt(i, 6).toString();
        switch (thangLuong) {
            case "01":
                cboThang.setSelectedIndex(0);
                break;
            case "02":
                cboThang.setSelectedIndex(1);
                break;
            case "03":
                cboThang.setSelectedIndex(2);
                break;
            case "04":
                cboThang.setSelectedIndex(3);
                break;
            case "05":
                cboThang.setSelectedIndex(4);
                break;
            case "06":
                cboThang.setSelectedIndex(5);
                break;
            case "07":
                cboThang.setSelectedIndex(6);
                break;
            case "08":
                cboThang.setSelectedIndex(7);
                break;
            case "09":
                cboThang.setSelectedIndex(8);
                break;
            case "10":
                cboThang.setSelectedIndex(9);
                break;
            case "11":
                cboThang.setSelectedIndex(10);
                break;
            case "12":
                cboThang.setSelectedIndex(11);
                break;
        }
        txtNam.setText(model.getValueAt(i, 7).toString());
        lblngaycong.setText(model.getValueAt(i, 8).toString() + "/26");
        lblngaytangca.setText(model.getValueAt(i, 9).toString());
        txtLuongNVHC.setText(model.getValueAt(i, 10).toString());

    }//GEN-LAST:event_jTableLuongThuclanhMouseClicked

    private void btnLammoiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnLammoiMouseClicked
        getLastMaLuong();
    }//GEN-LAST:event_btnLammoiMouseClicked

    private void btnXoaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnXoaMouseClicked

        conn = cn.getConnection();

        String sql = "DELETE FROM TinhLuongNVHC WHERE maLuong=?";

        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, txtMaLuongNVHC.getText());
            MyDialog dlg = new MyDialog("Bạn có muốn xóa không", MyDialog.WARNING_DIALOG);
            if (dlg.getAction() == MyDialog.OK_OPTION) {

                pst.executeUpdate();
                new MyDialog("Xóa thành công", MyDialog.SUCCESS_DIALOG);
            }

            DefaultTableModel model = (DefaultTableModel) jTableLuongThuclanh.getModel();
            model.setRowCount(0);
            show_Luong();
        } catch (SQLException ex) {
            Logger.getLogger(ChamCongNVHC.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnXoaMouseClicked

    private void jLabel11MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel11MouseClicked
        int i = jTableLuongThuclanh.getSelectedRow();
        TableModel model = jTableLuongThuclanh.getModel();
        String maLuong = model.getValueAt(i, 0).toString();
        String thangLuong = model.getValueAt(i, 6).toString();
        inPhieuLuongNVHC inphieu = new inPhieuLuongNVHC(tlnvhcList(), maLuong, thangLuong);
        inphieu.setVisible(true);
        inphieu.setAlwaysOnTop(true);
    }//GEN-LAST:event_jLabel11MouseClicked

    private void jLabel8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseClicked
        XuLyFileExcel xuatfile = new XuLyFileExcel();
        xuatfile.xuatExcel(jTableLuongThuclanh);
    }//GEN-LAST:event_jLabel8MouseClicked

    private void xemchitietchamcongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_xemchitietchamcongActionPerformed
        int i = jTableLuongThuclanh.getSelectedRow();
        TableModel model = jTableLuongThuclanh.getModel();
        String maCN = model.getValueAt(i, 1).toString();
        String thang = model.getValueAt(i, 6).toString();
        String nam = model.getValueAt(i, 7).toString();
        xemchitietchamcongNVHC xem = new xemchitietchamcongNVHC(thang, nam, maCN);
        xem.setVisible(true);
        xem.setAlwaysOnTop(true);
    }//GEN-LAST:event_xemchitietchamcongActionPerformed

    private void jMenuItemXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemXoaActionPerformed
        conn = cn.getConnection();
        int i = jTableLuongThuclanh.getSelectedRow();
        TableModel model = jTableLuongThuclanh.getModel();
        String maluong = model.getValueAt(i, 0).toString();
        String sql = "DELETE FROM TinhLuongNVHC WHERE maLuong=?";

        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, maluong);
            MyDialog dlg = new MyDialog("Bạn có muốn xóa không", MyDialog.WARNING_DIALOG);
            if (dlg.getAction() == MyDialog.OK_OPTION) {

                pst.executeUpdate();
                new MyDialog("Xóa thành công", MyDialog.SUCCESS_DIALOG);
            }

            DefaultTableModel models = (DefaultTableModel) jTableLuongThuclanh.getModel();
            models.setRowCount(0);
            show_Luong();
        } catch (SQLException ex) {
            Logger.getLogger(CapNhatNVHC.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jMenuItemXoaActionPerformed

    private void jTableLuongThuclanhMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableLuongThuclanhMouseReleased
        if (evt.getButton() == MouseEvent.BUTTON3) {
            //if(evt.isPopupTrigger()&& jTableDSNV.getSelectedRow()!=0){
            jPopupMenu1.show(evt.getComponent(), evt.getX(), evt.getY());
            // }
        }
    }//GEN-LAST:event_jTableLuongThuclanhMouseReleased

    public void show_ngayCong() {
        String Cong = Integer.toString(getTongSoNgayCong());
        lblngaycong.setText(Cong + "/26");
    }

    public int getTongSoNgayTangca() {
        String maNV = txtMaNVNVHC.getText();
        String thang = cboThang.getSelectedItem().toString();
        String nam = txtNam.getText();
        int namkt = Integer.parseInt(nam);
        int thangcong = Integer.parseInt(thang);
        int thangkt = thangcong + 1;
        if (thangkt > 12) {
            thangkt = 1;
            namkt = namkt + 1;
        }
        String thangBD = nam + "-" + thang + "-02";
        String thangKT = namkt + "-" + thangkt + "-01";
        try {
            conn = cn.getConnection();
            String sql = "SELECT  COUNT(*)  FROM ChamCongNVHC WHERE maNV =? and trangThai='Tangca' and  ngayCham BETWEEN CAST(? AS DATE) AND CAST(? AS DATE); ";
            Statement st = conn.createStatement();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, maNV);
            pst.setString(2, thangBD);
            pst.setString(3, thangKT);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                int tangca = rs.getInt(1);
                return tangca;

            }
        } catch (SQLException ex) {
            return -1;
        }
        return 0;
    }

    public int getTongSoNgayCong() {
        String maNV = txtMaNVNVHC.getText();
        String thang = cboThang.getSelectedItem().toString();
        String nam = txtNam.getText();
        int namkt = Integer.parseInt(nam);
        int thangcong = Integer.parseInt(thang);
        int thangkt = thangcong + 1;
        if (thangkt > 12) {
            thangkt = 1;
            namkt = namkt + 1;
        }
        String thangBD = nam + "-" + thang + "-02";
        String thangKT = namkt + "-" + thangkt + "-01";
        try {
            conn = cn.getConnection();
            String sql = "SELECT  COUNT( *)  FROM ChamCongNVHC WHERE maNV =? and trangThai='OK' and  ngayCham BETWEEN CAST(? AS DATE) AND CAST(? AS DATE); ";
            Statement st = conn.createStatement();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, maNV);
            pst.setString(2, thangBD);
            pst.setString(3, thangKT);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                int cong = rs.getInt(1);
                return cong;

            }
        } catch (SQLException ex) {
            return -1;
        }
        return 0;
    }

    public void showphucap() {
        this.hSo = ad.hSo();
        txtPhucap.setText(Integer.toString(hSo.get(0).getPCNVHC()));
    }

    public void getLastMaLuong() {
        try {

            conn = cn.getConnection();
            String sql = "select max(maLuong) as MALUONG from TinhLuongNVHC";
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            rs.next();
            rs.getString("MALUONG");
            if (rs.getString("MALUONG") == null) {
                txtMaLuongNVHC.setText("L0001");
            } else {
                Long mluong = Long.parseLong(rs.getString("MALUONG").substring(2, rs.getString("MALUONG").length()));
                mluong++;
                txtMaLuongNVHC.setText("L0" + String.format("%03d", mluong));
            }
        } catch (SQLException ex) {
            Logger.getLogger(CapNhatNVHC.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public int getTongSoNgayNghiKhongPhep() {
        String maNV = txtMaNVNVHC.getText();
        String thang = cboThang.getSelectedItem().toString();
        String nam = txtNam.getText();
        int namkt = Integer.parseInt(nam);
        int thangcong = Integer.parseInt(thang);
        int thangkt = thangcong + 1;
        if (thangkt > 12) {
            thangkt = 1;
            namkt = namkt + 1;
        }
        String thangBD = nam + "-" + thang + "-02";
        String thangKT = namkt + "-" + thangkt + "-01";
        try {
            conn = cn.getConnection();
            String sql = "select count(*) from ChamCongNVHC where maNV=?  and  ngayCham BETWEEN CAST(? AS DATE) AND CAST(? AS DATE) and trangThai='K' ";
            Statement st = conn.createStatement();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, maNV);
            pst.setString(2, thangBD);
            pst.setString(3, thangKT);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                return rs.getInt(1);

            }
        } catch (SQLException ex) {
            return -1;
        }
        return 0;
    }

    public int getTongSoNgayNghiCoPhep() {
        String maNV = txtMaNVNVHC.getText();
        String thang = cboThang.getSelectedItem().toString();
        String nam = txtNam.getText();
        int namkt = Integer.parseInt(nam);
        int thangcong = Integer.parseInt(thang);
        int thangkt = thangcong + 1;
        if (thangkt > 12) {
            thangkt = 1;
            namkt = namkt + 1;
        }
        String thangBD = nam + "-" + thang + "-02";
        String thangKT = namkt + "-" + thangkt + "-01";
        try {
            conn = cn.getConnection();
            String sql = "select count(*) from ChamCongNVHC where maNV=?  and  ngayCham BETWEEN CAST(? AS DATE) AND CAST(? AS DATE) and trangThai='P' ";
            Statement st = conn.createStatement();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, maNV);
            pst.setString(2, thangBD);
            pst.setString(3, thangKT);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                return rs.getInt(1);

            }
        } catch (SQLException ex) {
            return -1;
        }
        return 0;
    }

    public float tinhLuong() {
        this.hSo = ad.hSo();
        float hstc = hSo.get(0).getHSLTCNVHC();
        float hsl = Float.parseFloat(txtHSL.getText());
        float luongngay = Float.parseFloat(txtluongCB.getText()) / 26;
        float luongtangca = getTongSoNgayTangca() * luongngay * hstc;
        float luongngaynghi = getTongSoNgayNghiKhongPhep() * luongngay;
        float phuCap = Float.parseFloat(txtPhucap.getText());
        if (getTongSoNgayNghiCoPhep() > 1) {
            luongngaynghi = (getTongSoNgayNghiKhongPhep() + (getTongSoNgayNghiCoPhep() - 1)) * luongngay;
        }
        float luongthang = getTongSoNgayCong() * luongngay;
        float thucLanh = (luongthang + luongtangca + phuCap - luongngaynghi) * hsl;
        return thucLanh;
    }

    public boolean checkngaynghi() {
        boolean ngaynghi_exit = false;
        Float phucap = Float.parseFloat(txtPhucap.getText());

        if ((getTongSoNgayNghiCoPhep() + getTongSoNgayNghiKhongPhep()) >= 10) {
            phucap = phucap / 2;
            txtPhucap.setText(Float.toString(phucap));
            new MyDialog("Số ngày nghỉ vượt quá 10 ngày nên giảm phụ cấp", MyDialog.INFO_DIALOG);
            return ngaynghi_exit;
        }

        return ngaynghi_exit;
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel btnLammoi;
    private javax.swing.JLabel btnXoa;
    private javax.swing.JLabel btntinhluong;
    private javax.swing.JComboBox<String> cboThang;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JMenuItem jMenuItemXoa;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JPopupMenu.Separator jSeparator6;
    private javax.swing.JTable jTableLuongThuclanh;
    private javax.swing.JTable jTableNhanVien;
    private javax.swing.JLabel lblngaycong;
    private javax.swing.JLabel lblngaytangca;
    private javax.swing.JTextField txtHSL;
    private javax.swing.JTextField txtHoTenNVHC;
    private javax.swing.JTextField txtLuongNVHC;
    private javax.swing.JTextField txtMaLuongNVHC;
    private javax.swing.JTextField txtMaNVNVHC;
    private javax.swing.JTextField txtNam;
    private javax.swing.JTextField txtPhucap;
    private javax.swing.JTextField txtluongCB;
    private javax.swing.JMenuItem xemchitietchamcong;
    // End of variables declaration//GEN-END:variables
}
