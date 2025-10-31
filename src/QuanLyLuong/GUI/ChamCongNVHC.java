/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package QuanLyLuong.GUI;

import custom.MyDialog;
import QuanLyLuong.DTO.NhanVienHanhChinh;
import QuanLyLuongQuanAoPoLa.ConnectSQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import custom.MyTable;
import java.util.ArrayList;
import QuanLyLuong.DTO.ChamCongNhanVienHanhChinh;
import QuanLyLuong.DTO.NhanVienHanhChinh;
import java.awt.Image;
import java.awt.event.MouseEvent;
import java.util.Calendar;
import javax.swing.ImageIcon;

/**
 *
 * @author Admin
 */
public class ChamCongNVHC extends javax.swing.JPanel {

    private CapNhatNVHC capnhatNVHC = new CapNhatNVHC();
    private ArrayList<NhanVienHanhChinh> listNhanVien = null;
    String trangThai;

    ConnectSQL cn = new ConnectSQL();
    Connection conn;
    ResultSet rs;

    public ChamCongNVHC() {
        initComponents();
        show_NhanVien();
        show_ChamCong();
        getLastMaCa();

    }

    public ArrayList<ChamCongNhanVienHanhChinh> ccnvhcList() {
        ArrayList<ChamCongNhanVienHanhChinh> ccnvhcList = new ArrayList<>();
        try {
            conn = cn.getConnection();
            String sql = "select *from ChamCongNVHC";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            ChamCongNhanVienHanhChinh ccnvhc;
            while (rs.next()) {
                ccnvhc = new ChamCongNhanVienHanhChinh(rs.getString("maNV"), rs.getString("tenNV"), rs.getString("maCa"), rs.getString("caLam"), rs.getString("gioLam"), rs.getString("luongTheoCa"), rs.getString("ngayCham"), rs.getString("trangThai"));
                ccnvhcList.add(ccnvhc);
            }
        } catch (Exception e) {
        }
        return ccnvhcList;
    }

    public void show_ChamCong() {
        ArrayList<ChamCongNhanVienHanhChinh> list = ccnvhcList();
        DefaultTableModel model = (DefaultTableModel) jTableChamCong.getModel();
        Object[] row = new Object[7];
        for (int i = 0; i < list.size(); i++) {

            row[0] = list.get(i).getMaNV();
            row[1] = list.get(i).getTenNV();
            row[2] = list.get(i).getMaCa();
            row[3] = list.get(i).getCa();
            row[4] = list.get(i).getGioLam();

            row[5] = list.get(i).getNgayCham();
            row[6] = list.get(i).getTrangThai();
            model.addRow(row);

        }
    }

    public void show_NhanVien() {
        this.listNhanVien = capnhatNVHC.nvhcList();
        DefaultTableModel model = (DefaultTableModel) jTableNhanVien.getModel();
        Object[] row = new Object[2];
        for (int i = 0; i < listNhanVien.size(); i++) {
            row[0] = listNhanVien.get(i).getMaNV();
            row[1] = listNhanVien.get(i).getTenNV();
            model.addRow(row);
        }
    }

    public boolean checkMaCa() {
        PreparedStatement st;
        ResultSet rs;
        boolean maCa_exit = false;
        String query = "select *from ChamCongNVHC where maCa = ?";

        try {
            st = ConnectSQL.getConnection().prepareStatement(query);
            st.setString(1, txtMaCa.getText());
            rs = st.executeQuery();

            if (rs.next()) {
                maCa_exit = true;
                new MyDialog("Trùng mã ca", MyDialog.INFO_DIALOG);
            }
        } catch (SQLException ex) {

        }
        return maCa_exit;
    }

    public boolean checkNgaycong() {
        boolean ngaycong_exit = false;
        PreparedStatement st;
        ResultSet rs;
        String query = "select trangThai from ChamCongNVHC where maNV = ? and ngayCham=?";

        try {
            st = ConnectSQL.getConnection().prepareStatement(query);
            st.setString(1, txtMaNVHC.getText());
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String date = sdf.format(txtNgayChamNVHC.getDate());

            st.setString(2, date);
            rs = st.executeQuery();

            if (rs.next()) {
                ngaycong_exit = true;
                new MyDialog("Đã chấm công nhân viên này trong ngày", MyDialog.INFO_DIALOG);
            }
        } catch (SQLException ex) {

        }

        return ngaycong_exit;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPopupMenu2 = new javax.swing.JPopupMenu();
        jMenuItemxoa = new javax.swing.JMenuItem();
        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtNgayChamNVHC = new com.toedter.calendar.JDateChooser();
        jLabel3 = new javax.swing.JLabel();
        cboCaLamNVHC = new javax.swing.JComboBox<>();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtMaCa = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtMaNVHC = new javax.swing.JTextField();
        txtGioLamNVHC1 = new javax.swing.JTextField();
        txtTenNV = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        coMat = new javax.swing.JRadioButton();
        nghiCoPhep = new javax.swing.JRadioButton();
        nghiKhongPhep = new javax.swing.JRadioButton();
        tangCa = new javax.swing.JRadioButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTableChamCong = new MyTable();
        ;
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableNhanVien = new MyTable();
        jPanel5 = new javax.swing.JPanel();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        btnreset = new javax.swing.JLabel();
        jSeparator4 = new javax.swing.JSeparator();
        btnChamCong = new javax.swing.JLabel();
        btnXoa = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();

        jMenuItemxoa.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jMenuItemxoa.setForeground(new java.awt.Color(255, 51, 51));
        jMenuItemxoa.setText("xóa");
        jMenuItemxoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemxoaActionPerformed(evt);
            }
        });
        jPopupMenu2.add(jMenuItemxoa);

        setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(51, 51, 255));
        jLabel1.setText("CHẤM CÔNG NVHC");
        jLabel1.setOpaque(true);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thông tin chấm công", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 12), new java.awt.Color(51, 51, 255))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel2.setText("Ngày chấm");

        txtNgayChamNVHC.setDateFormatString("dd/MM/yyyy");
        txtNgayChamNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel3.setText("Ca làm");

        cboCaLamNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        cboCaLamNVHC.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ca 1", "Ca 2" }));
        cboCaLamNVHC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboCaLamNVHCActionPerformed(evt);
            }
        });

        jSeparator1.setBackground(new java.awt.Color(255, 51, 51));
        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jLabel4.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel4.setText("Mã ca ");

        jLabel5.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel5.setText("Giờ làm");

        txtMaCa.setEnabled(false);
        txtMaCa.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        jLabel12.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel12.setText("Mã nhân viên");

        txtMaNVHC.setEnabled(false);
        txtMaNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtMaNVHC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMaNVHCActionPerformed(evt);
            }
        });

        txtGioLamNVHC1.setEnabled(false);
        txtGioLamNVHC1.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        txtTenNV.setEnabled(false);
        txtTenNV.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        jLabel9.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel9.setText("Tên NV");

        buttonGroup1.add(coMat);
        coMat.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        coMat.setText("Có mặt");

        buttonGroup1.add(nghiCoPhep);
        nghiCoPhep.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        nghiCoPhep.setText("Nghỉ không phép");
        nghiCoPhep.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nghiCoPhepActionPerformed(evt);
            }
        });

        buttonGroup1.add(nghiKhongPhep);
        nghiKhongPhep.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        nghiKhongPhep.setText("Nghỉ có phép");

        buttonGroup1.add(tangCa);
        tangCa.setEnabled(false);
        tangCa.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        tangCa.setText("Tăng ca");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtTenNV)
                    .addComponent(txtNgayChamNVHC, javax.swing.GroupLayout.DEFAULT_SIZE, 160, Short.MAX_VALUE)
                    .addComponent(cboCaLamNVHC, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtMaNVHC))
                .addGap(104, 104, 104)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 102, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtMaCa, javax.swing.GroupLayout.DEFAULT_SIZE, 158, Short.MAX_VALUE)
                            .addComponent(txtGioLamNVHC1, javax.swing.GroupLayout.DEFAULT_SIZE, 158, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(coMat)
                        .addGap(38, 38, 38)
                        .addComponent(nghiCoPhep)
                        .addGap(18, 18, 18)
                        .addComponent(nghiKhongPhep)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                        .addComponent(tangCa)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNgayChamNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(cboCaLamNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel12)
                            .addComponent(txtMaNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtMaCa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(37, 37, 37)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(txtGioLamNVHC1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtTenNV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel9))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(coMat)
                        .addComponent(nghiCoPhep)
                        .addComponent(nghiKhongPhep)
                        .addComponent(tangCa)))
                .addContainerGap(13, Short.MAX_VALUE))
        );

        jTableChamCong.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã NV", "Tên NV", "Mã ca", "Ca làm", "Giờ làm", "Ngày chấm", "Trạng thái"
            }
        ));
        jTableChamCong.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableChamCongMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jTableChamCongMouseReleased(evt);
            }
        });
        jScrollPane2.setViewportView(jTableChamCong);

        jTableNhanVien.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã NV", "Tên NV"
            }
        ));
        jTableNhanVien.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableNhanVienMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTableNhanVien);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Chức năng", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 12), java.awt.Color.blue)); // NOI18N

        jSeparator2.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator2.setToolTipText("");

        jSeparator3.setOrientation(javax.swing.SwingConstants.VERTICAL);

        btnreset.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnreset.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/reset (1).png"))); // NOI18N
        btnreset.setText("Đặt lại chấm công");
        btnreset.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnresetMouseClicked(evt);
            }
        });

        jSeparator4.setOrientation(javax.swing.SwingConstants.VERTICAL);

        btnChamCong.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnChamCong.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/check (1).png"))); // NOI18N
        btnChamCong.setText("Chấm công");
        btnChamCong.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnChamCongMouseClicked(evt);
            }
        });

        btnXoa.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnXoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/xoaaa.png"))); // NOI18N
        btnXoa.setText("Xóa");
        btnXoa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnXoaMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(btnChamCong, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnreset, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator2, javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(jSeparator3)
            .addComponent(btnreset, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE)
            .addComponent(jSeparator4)
            .addComponent(btnChamCong, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnXoa, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jLabel13.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(51, 51, 255));
        jLabel13.setText("Danh sách nhân viên");

        jLabel14.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(51, 51, 255));
        jLabel14.setText("Trạng thái");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(0, 0, Short.MAX_VALUE))
            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel14)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel13)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 542, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel13)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(630, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtMaNVHCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMaNVHCActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMaNVHCActionPerformed

    private void jTableNhanVienMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableNhanVienMouseClicked
        int i = jTableNhanVien.getSelectedRow();
        TableModel model = jTableNhanVien.getModel();
        txtMaNVHC.setText(model.getValueAt(i, 0).toString());
        txtTenNV.setText(model.getValueAt(i, 1).toString());

    }//GEN-LAST:event_jTableNhanVienMouseClicked

    private void nghiCoPhepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nghiCoPhepActionPerformed

    }//GEN-LAST:event_nghiCoPhepActionPerformed

    private void btnChamCongMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnChamCongMouseClicked
        conn = cn.getConnection();
        if (!checkNgaycong() && !checkMaCa()) {
            String sql = "insert into ChamCongNVHC(maNV,tenNV,maCa,caLam,gioLam,ngayCham,trangThai) values(?,?,?,?,?,?,?)";
            try {
                PreparedStatement pst = conn.prepareStatement(sql);

                pst.setString(1, txtMaNVHC.getText());
                pst.setString(2, txtTenNV.getText());
                pst.setString(3, txtMaCa.getText());
                String ca;
                ca = cboCaLamNVHC.getSelectedItem().toString();
                pst.setString(4, ca);
                pst.setString(5, txtGioLamNVHC1.getText());

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                String date = sdf.format(txtNgayChamNVHC.getDate());

                pst.setString(6, date);

                if (coMat.isSelected()) {
                    trangThai = "Ok";
                }
                if (nghiCoPhep.isSelected()) {
                    trangThai = "K";
                }
                if (nghiKhongPhep.isSelected()) {
                    trangThai = "P";
                }
                if (tangCa.isSelected()) {
                    trangThai = "Tangca";
                }
                pst.setString(7, trangThai);
                pst.executeUpdate();
                DefaultTableModel model = (DefaultTableModel) jTableChamCong.getModel();
                model.setRowCount(0);
                show_ChamCong();
                new MyDialog("Chấm công thành công", MyDialog.SUCCESS_DIALOG);
                getLastMaCa();
            } catch (SQLException ex) {
                Logger.getLogger(CapNhatNVHC.class.getName()).log(Level.SEVERE, null, ex);

            }
        }


    }//GEN-LAST:event_btnChamCongMouseClicked

    private void cboCaLamNVHCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboCaLamNVHCActionPerformed

        String ca = cboCaLamNVHC.getSelectedItem().toString();
        switch (ca) {
            case "Ca 1":
                txtGioLamNVHC1.setText("7h-17h30");

                tangCa.setEnabled(false);
                coMat.setEnabled(true);
                nghiKhongPhep.setEnabled(true);
                nghiCoPhep.setEnabled(true);
                coMat.setSelected(true);

                break;
            case "Ca 2":
                txtGioLamNVHC1.setText("18h-23h");

                nghiCoPhep.setEnabled(false);
                tangCa.setEnabled(true);
                nghiKhongPhep.setEnabled(false);

                tangCa.setSelected(true);
                coMat.setEnabled(false);

                break;
        }
    }//GEN-LAST:event_cboCaLamNVHCActionPerformed

    private void btnXoaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnXoaMouseClicked
        conn = cn.getConnection();

        String sql = "DELETE FROM ChamCongNVHC WHERE maCa=?";

        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, txtMaCa.getText());
            MyDialog dlg = new MyDialog("Bạn có muốn xóa không", MyDialog.WARNING_DIALOG);
            if (dlg.getAction() == MyDialog.OK_OPTION) {

                pst.executeUpdate();
                new MyDialog("Xóa thành công", MyDialog.SUCCESS_DIALOG);
            }

            DefaultTableModel model = (DefaultTableModel) jTableChamCong.getModel();
            model.setRowCount(0);
            show_ChamCong();
        } catch (SQLException ex) {
            Logger.getLogger(ChamCongNVHC.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnXoaMouseClicked

    private void jTableChamCongMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableChamCongMouseClicked
        int i = jTableChamCong.getSelectedRow();
        TableModel model = jTableChamCong.getModel();

        txtMaNVHC.setText(model.getValueAt(i, 0).toString());
        txtTenNV.setText(model.getValueAt(i, 1).toString());
        txtMaCa.setText(model.getValueAt(i, 2).toString());
        String caLam = model.getValueAt(i, 3).toString();
        switch (caLam) {
            case "Ca 1":
                cboCaLamNVHC.setSelectedIndex(0);
                break;
            case "Ca 2":
                cboCaLamNVHC.setSelectedIndex(1);
                break;
        }
        txtGioLamNVHC1.setText(model.getValueAt(i, 4).toString());

        try {
            int srow = jTableChamCong.getSelectedRow();
            Date date = new SimpleDateFormat("yyyy-MM-dd").parse((String) model.getValueAt(srow, 5));
            txtNgayChamNVHC.setDate(date);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        String trangThai = model.getValueAt(i, 6).toString();
        if (trangThai.equals("Có mặt")) {
            coMat.setSelected(true);
        } else if (trangThai.equals("Nghỉ có phép")) {
            nghiCoPhep.setSelected(true);
        } else if (trangThai.equals("Tăng ca")) {
            tangCa.setSelected(true);
        } else {
            nghiKhongPhep.setSelected(true);
        }


    }//GEN-LAST:event_jTableChamCongMouseClicked

    private void btnresetMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnresetMouseClicked
        txtMaNVHC.setText("");
        txtTenNV.setText("");
        getLastMaCa();

        txtGioLamNVHC1.setText("");
        txtNgayChamNVHC.setDate(null);
        cboCaLamNVHC.setSelectedIndex(-1);

    }//GEN-LAST:event_btnresetMouseClicked

    private void jMenuItemxoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemxoaActionPerformed
        conn = cn.getConnection();
        int i = jTableChamCong.getSelectedRow();
        TableModel model = jTableChamCong.getModel();
        String maCa = model.getValueAt(i, 2).toString();
        String sql = "DELETE FROM ChamCongNVHC WHERE ttmaCa=?";

        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, maCa);
            MyDialog dlg = new MyDialog("Bạn có muốn xóa không", MyDialog.WARNING_DIALOG);
            if (dlg.getAction() == MyDialog.OK_OPTION) {

                pst.executeUpdate();
                new MyDialog("Xóa thành công", MyDialog.SUCCESS_DIALOG);
            }

            DefaultTableModel models = (DefaultTableModel) jTableChamCong.getModel();
            models.setRowCount(0);
            show_ChamCong();
        } catch (SQLException ex) {
            Logger.getLogger(CapNhatNVHC.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jMenuItemxoaActionPerformed

    private void jTableChamCongMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableChamCongMouseReleased
        if (evt.getButton() == MouseEvent.BUTTON3) {
            //if(evt.isPopupTrigger()&& jTableDSNV.getSelectedRow()!=0){
            jPopupMenu2.show(evt.getComponent(), evt.getX(), evt.getY());
            // }
        }
    }//GEN-LAST:event_jTableChamCongMouseReleased
    public void getLastMaCa() {
        try {

            conn = cn.getConnection();
            String sql = "select max(maCa) as MACA from ChamCongNVHC";
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            rs.next();
            rs.getString("MACA");
            if (rs.getString("MACA") == null) {
                txtMaCa.setText("C0001");
            } else {
                Long mca = Long.parseLong(rs.getString("MACA").substring(2, rs.getString("MACA").length()));
                mca++;
                txtMaCa.setText("C0" + String.format("%03d", mca));
            }
        } catch (SQLException ex) {
            Logger.getLogger(CapNhatNVHC.class.getName()).log(Level.SEVERE, null, ex);
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel btnChamCong;
    private javax.swing.JLabel btnXoa;
    private javax.swing.JLabel btnreset;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox<String> cboCaLamNVHC;
    private javax.swing.JRadioButton coMat;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JMenuItem jMenuItemxoa;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPopupMenu jPopupMenu2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JTable jTableChamCong;
    private javax.swing.JTable jTableNhanVien;
    private javax.swing.JRadioButton nghiCoPhep;
    private javax.swing.JRadioButton nghiKhongPhep;
    private javax.swing.JRadioButton tangCa;
    private javax.swing.JTextField txtGioLamNVHC1;
    private javax.swing.JTextField txtMaCa;
    private javax.swing.JTextField txtMaNVHC;
    private com.toedter.calendar.JDateChooser txtNgayChamNVHC;
    private javax.swing.JTextField txtTenNV;
    // End of variables declaration//GEN-END:variables
}
