/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package QuanLyLuong.GUI;

import QuanLyLuong.DTO.NhanVienHanhChinh;
import custom.MyTable;
import custom.MyDialog;
import QuanLyLuongQuanAoPoLa.ConnectSQL;

import QuanLyLuong_BUS.NVHC_Bus;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.table.TableModel;

/**
 *
 * @author Admin
 */
public class CapNhatNVHC extends javax.swing.JPanel {

    String filename = null;
    byte[] person_image = null;

    ConnectSQL cn = new ConnectSQL();
    Connection conn;
    ResultSet rs;

    /**
     * Creates new form CapNhatNVHC
     */
    public CapNhatNVHC() {
        initComponents();
        show_NVHC();
        getLastMaNV();
    }

    public ArrayList<NhanVienHanhChinh> nvhcList() {
        ArrayList<NhanVienHanhChinh> nvhcList = new ArrayList<>();
        try {
            conn = cn.getConnection();
            String sql = "select *from NVHC";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            NhanVienHanhChinh nvhc;
            while (rs.next()) {
                nvhc = new NhanVienHanhChinh(rs.getString("maNV"), rs.getString("tenNV"), rs.getString("CMND"), rs.getString("ngaySinh"), rs.getString("gioiTinh"), rs.getString("diaChi"), rs.getString("sDT"), rs.getString("maPB"), rs.getString("phongBan"), rs.getLong("luongCoBan"), rs.getLong("heSoLuong"), rs.getBytes("images"));
                nvhcList.add(nvhc);
            }
        } catch (Exception e) {
        }
        return nvhcList;
    }

    public void show_NVHC() {
        ArrayList<NhanVienHanhChinh> list = nvhcList();
        DefaultTableModel model = (DefaultTableModel) jTableDSNV.getModel();
        Object[] row = new Object[12];
        for (int i = 0; i < list.size(); i++) {
            row[0] = list.get(i).getMaNV();
            row[1] = list.get(i).getTenNV();
            row[2] = list.get(i).getCMND();
            row[3] = list.get(i).getNgaySinh();
            row[4] = list.get(i).getGioiTinh();
            row[5] = list.get(i).getDiaChi();
            row[6] = list.get(i).getsDT();
            row[7] = list.get(i).getMaPB();
            row[8] = list.get(i).getpB();
            row[9] = list.get(i).getLuongCoBan();
            row[10] = list.get(i).getHeSoLuong();
            model.addRow(row);
        }
    }

    public void show_TimKiem() {
        try {
            DefaultTableModel model = (DefaultTableModel) jTableDSNV.getModel();
            Object[] row = new Object[12];
            conn = cn.getConnection();
            String sql = "select *from NVHC where maNV =?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, txtTimKiem.getText());
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                row[0] = rs.getString("maNV");
                row[1] = rs.getString("tenNV");
                row[2] = rs.getString("CMND");
                row[3] = rs.getDate("ngaySinh");
                row[4] = rs.getString("gioiTinh");
                row[5] = rs.getString("diaChi");
                row[6] = rs.getString("sDT");
                row[7] = rs.getString("maPB");
                row[8] = rs.getString("luongCoBan");
                row[9] = rs.getString("heSoLuong");
                model.addRow(row);

            }

        } catch (SQLException ex) {
            Logger.getLogger(CapNhatNVHC.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    public boolean checkMaNV(String maNV) {
        PreparedStatement st;
        ResultSet rs;
        boolean maNV_exit = false;
        String query = "select *from NVHC where maNV = ?";
        try {
            st = ConnectSQL.getConnection().prepareStatement(query);
            st.setString(1, maNV);
            rs = st.executeQuery();

            if (rs.next()) {
                maNV_exit = true;
                new MyDialog("Trùng mã nhân viên", MyDialog.ERROR_DIALOG);
            }
        } catch (SQLException ex) {

        }
        return maNV_exit;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPopupMenu2 = new javax.swing.JPopupMenu();
        jMenuItemxoa = new javax.swing.JMenuItem();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        txtMaNVHC = new javax.swing.JTextField();
        lblPhongBanNVHC = new javax.swing.JLabel();
        txtCMNDNVHC = new javax.swing.JTextField();
        txtDiaChiNVHC = new javax.swing.JTextField();
        lblGioiTinhNVHC = new javax.swing.JLabel();
        txtSDT = new javax.swing.JTextField();
        lblCMNDNVHC = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lblMaPB = new javax.swing.JLabel();
        cboGioiTinhNVHC = new javax.swing.JComboBox<>();
        lblNgaySinhNVHC = new javax.swing.JLabel();
        lblHoTenNVHC = new javax.swing.JLabel();
        txtHoTenNVHC = new javax.swing.JTextField();
        lblMaNVHC = new javax.swing.JLabel();
        lblDiaChiNVHC = new javax.swing.JLabel();
        cboMaPBNVHC = new javax.swing.JComboBox<>();
        cboPhongBanNVHC = new javax.swing.JComboBox<>();
        jPanel6 = new javax.swing.JPanel();
        lblanh = new javax.swing.JLabel();
        btnchonanh = new javax.swing.JButton();
        txtNgaySinh = new com.toedter.calendar.JDateChooser();
        lblNgaySinhNVHC1 = new javax.swing.JLabel();
        txtLCB = new javax.swing.JTextField();
        lblNgaySinhNVHC2 = new javax.swing.JLabel();
        cboHSL = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableDSNV = new MyTable();
        jLabel5 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        btnSua = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        btnXoa = new javax.swing.JLabel();
        pnlThem = new javax.swing.JPanel();
        btnThem = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        txtTimKiem = new javax.swing.JTextField();
        jSeparator3 = new javax.swing.JSeparator();
        jPanel7 = new javax.swing.JPanel();
        btnLamMoi = new javax.swing.JLabel();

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
        setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(51, 51, 255));
        jLabel1.setText("NHÂN VIÊN HÀNH CHÍNH");
        jLabel1.setOpaque(true);

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thông tin nhân viên", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 12), java.awt.Color.blue)); // NOI18N

        txtMaNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtMaNVHC.setEnabled(false);

        lblPhongBanNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblPhongBanNVHC.setText("Phòng ban");

        txtCMNDNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        txtDiaChiNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtDiaChiNVHC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDiaChiNVHCActionPerformed(evt);
            }
        });

        lblGioiTinhNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblGioiTinhNVHC.setText("Giới tính");

        txtSDT.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        lblCMNDNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblCMNDNVHC.setText("CMND");

        jLabel2.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel2.setText("SĐT");

        lblMaPB.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblMaPB.setText("Mã PB");

        cboGioiTinhNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        cboGioiTinhNVHC.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nam", "Nữ", " " }));
        cboGioiTinhNVHC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboGioiTinhNVHCActionPerformed(evt);
            }
        });

        lblNgaySinhNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblNgaySinhNVHC.setText("Ngày sinh");

        lblHoTenNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblHoTenNVHC.setText("Họ tên");

        txtHoTenNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        lblMaNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblMaNVHC.setText("Mã NV");

        lblDiaChiNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblDiaChiNVHC.setText("Địa chỉ");

        cboMaPBNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        cboMaPBNVHC.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "PB01", "PB02", " " }));
        cboMaPBNVHC.setToolTipText("");

        cboPhongBanNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        cboPhongBanNVHC.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ban quản lý", "Ban kế toán", "Ban marketing", "Ban thiết kế", " ", " " }));

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblanh, javax.swing.GroupLayout.DEFAULT_SIZE, 191, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblanh, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        btnchonanh.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        btnchonanh.setText("chọn ảnh");
        btnchonanh.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnchonanhMouseClicked(evt);
            }
        });
        btnchonanh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnchonanhActionPerformed(evt);
            }
        });

        txtNgaySinh.setDateFormatString("dd/MM/yyyy");
        txtNgaySinh.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        lblNgaySinhNVHC1.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblNgaySinhNVHC1.setText("Lương cơ bản");

        txtLCB.setEnabled(false);
        txtLCB.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtLCB.setForeground(new java.awt.Color(255, 51, 51));
        txtLCB.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtLCB.setText("6000000");
        txtLCB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtLCBActionPerformed(evt);
            }
        });

        lblNgaySinhNVHC2.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblNgaySinhNVHC2.setText("Hệ số lương");

        cboHSL.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5" }));
        cboHSL.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboHSLActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(72, 72, 72)
                .addComponent(btnchonanh)
                .addGap(18, 18, 18)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblGioiTinhNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDiaChiNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblHoTenNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNgaySinhNVHC1))
                .addGap(32, 32, 32)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(cboGioiTinhNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(lblMaNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtMaNVHC))
                    .addComponent(txtDiaChiNVHC, javax.swing.GroupLayout.DEFAULT_SIZE, 314, Short.MAX_VALUE)
                    .addComponent(txtSDT)
                    .addComponent(txtHoTenNVHC)
                    .addComponent(txtLCB))
                .addGap(42, 42, 42)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(lblMaPB, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cboMaPBNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(lblPhongBanNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cboPhongBanNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(lblNgaySinhNVHC)
                                .addComponent(lblCMNDNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lblNgaySinhNVHC2))
                        .addGap(38, 38, 38)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtNgaySinh, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtCMNDNVHC, javax.swing.GroupLayout.DEFAULT_SIZE, 218, Short.MAX_VALUE)
                            .addComponent(cboHSL, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(189, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblMaPB)
                            .addComponent(cboMaPBNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtMaNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblGioiTinhNVHC)
                            .addComponent(lblMaNVHC)
                            .addComponent(cboGioiTinhNVHC))
                        .addGap(25, 25, 25)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtSDT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2)
                            .addComponent(lblPhongBanNVHC)
                            .addComponent(cboPhongBanNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(19, 19, 19)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblDiaChiNVHC)
                            .addComponent(txtDiaChiNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblCMNDNVHC)
                            .addComponent(txtCMNDNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(21, 21, 21)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblHoTenNVHC)
                            .addComponent(txtHoTenNVHC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblNgaySinhNVHC))))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtLCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNgaySinhNVHC1)
                    .addComponent(lblNgaySinhNVHC2)
                    .addComponent(cboHSL, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(33, 33, 33))
            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnchonanh)
                .addContainerGap())
        );

        jTableDSNV.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jTableDSNV.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã NV", "Tên NV", "CMND", "Ngày sinh", "Giới tính", "Địa chỉ", "Số điện thoại", "Mã PB", "Phòng ban", "Lương cơ bản", "Hệ số lương"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, true, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableDSNV.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableDSNVMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jTableDSNVMouseReleased(evt);
            }
        });
        jScrollPane1.setViewportView(jTableDSNV);

        jLabel5.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel5.setForeground(java.awt.Color.blue);
        jLabel5.setText("Danh sách");

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Chức năng", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 12), java.awt.Color.blue)); // NOI18N

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        btnSua.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnSua.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/sua.png"))); // NOI18N
        btnSua.setText("        Sửa");
        btnSua.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnSuaMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnSua, javax.swing.GroupLayout.DEFAULT_SIZE, 51, Short.MAX_VALUE)
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        btnXoa.setBackground(new java.awt.Color(204, 0, 255));
        btnXoa.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnXoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/xoaaa.png"))); // NOI18N
        btnXoa.setText("        Xóa");
        btnXoa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnXoaMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btnXoa, javax.swing.GroupLayout.DEFAULT_SIZE, 138, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnXoa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pnlThem.setBackground(new java.awt.Color(255, 255, 255));
        pnlThem.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pnlThemMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pnlThemMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pnlThemMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                pnlThemMousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                pnlThemMouseReleased(evt);
            }
        });

        btnThem.setBackground(new java.awt.Color(255, 255, 255));
        btnThem.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnThem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/logothem (1).png"))); // NOI18N
        btnThem.setText("       Thêm");
        btnThem.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnThemMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnThemMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnThemMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btnThemMousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                btnThemMouseReleased(evt);
            }
        });

        javax.swing.GroupLayout pnlThemLayout = new javax.swing.GroupLayout(pnlThem);
        pnlThem.setLayout(pnlThemLayout);
        pnlThemLayout.setHorizontalGroup(
            pnlThemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlThemLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnlThemLayout.setVerticalGroup(
            pnlThemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlThemLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator1.setToolTipText("");

        jSeparator2.setOrientation(javax.swing.SwingConstants.VERTICAL);

        txtTimKiem.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtTimKiem.setText("Tìm kiếm bằng mã NV");
        txtTimKiem.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtTimKiemFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtTimKiemFocusLost(evt);
            }
        });
        txtTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTimKiemActionPerformed(evt);
            }
        });
        txtTimKiem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtTimKiemKeyReleased(evt);
            }
        });

        jSeparator3.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));

        btnLamMoi.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnLamMoi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/sua.png"))); // NOI18N
        btnLamMoi.setText("Làm mới");
        btnLamMoi.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnLamMoiMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap(26, Short.MAX_VALUE)
                .addComponent(btnLamMoi))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btnLamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlThem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(330, 330, 330)
                .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(194, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator2)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(jSeparator3, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(pnlThem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(0, 0, Short.MAX_VALUE))
            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(94, Short.MAX_VALUE))
        );

        jPanel2.getAccessibleContext().setAccessibleDescription("");
    }// </editor-fold>//GEN-END:initComponents

    private void cboGioiTinhNVHCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboGioiTinhNVHCActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboGioiTinhNVHCActionPerformed

    private void txtDiaChiNVHCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDiaChiNVHCActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDiaChiNVHCActionPerformed

    private void btnThemMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnThemMouseClicked
        conn = cn.getConnection();
        String maNV = txtMaNVHC.getText();
        NVHC_Bus check = new NVHC_Bus();
        if (!checkMaNV(maNV) && !check.checkTxt(txtSDT.getText(), txtDiaChiNVHC.getText(), txtHoTenNVHC.getText(), txtCMNDNVHC.getText(), txtNgaySinh.getDate(), person_image)) {
            String sql = "insert into NVHC(maNV,tenNV,CMND,ngaySinh,gioiTinh,diaChi,sDT,maPB,phongBan,luongCoBan,heSoLuong,images) values(?,?,?,?,?,?,?,?,?,?,?,?)";
            try {
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, txtMaNVHC.getText());
                pst.setString(2, txtHoTenNVHC.getText());
                pst.setString(3, txtCMNDNVHC.getText());
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                String date = sdf.format(txtNgaySinh.getDate());
                pst.setString(4, date);
                String gioiTinh;
                gioiTinh = cboGioiTinhNVHC.getSelectedItem().toString();
                pst.setString(5, gioiTinh);
                pst.setString(6, txtDiaChiNVHC.getText());
                pst.setString(7, txtSDT.getText());

                String maPB;
                maPB = cboMaPBNVHC.getSelectedItem().toString();
                pst.setString(8, maPB);
                String pb;
                pb = cboPhongBanNVHC.getSelectedItem().toString();
                pst.setString(9, pb);

                pst.setString(10, txtLCB.getText());
                String hsl;
                hsl = cboHSL.getSelectedItem().toString();
                pst.setString(11, hsl);
                pst.setBytes(12, person_image);
                pst.executeUpdate();
                DefaultTableModel model = (DefaultTableModel) jTableDSNV.getModel();
                model.setRowCount(0);
                getLastMaNV();
                show_NVHC();
                new MyDialog("thêm thành công", MyDialog.SUCCESS_DIALOG);

            } catch (SQLException ex) {
                Logger.getLogger(CapNhatNVHC.class.getName()).log(Level.SEVERE, null, ex);
            }
        }


    }//GEN-LAST:event_btnThemMouseClicked


    private void btnchonanhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnchonanhActionPerformed

    }//GEN-LAST:event_btnchonanhActionPerformed

    private void jTableDSNVMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableDSNVMouseClicked
        int i = jTableDSNV.getSelectedRow();
        TableModel model = jTableDSNV.getModel();
        txtMaNVHC.setText(model.getValueAt(i, 0).toString());
        txtHoTenNVHC.setText(model.getValueAt(i, 1).toString());
        txtCMNDNVHC.setText(model.getValueAt(i, 2).toString());
        try {
            int srow = jTableDSNV.getSelectedRow();
            Date date = new SimpleDateFormat("yyyy-MM-dd").parse((String) model.getValueAt(srow, 3));
            txtNgaySinh.setDate(date);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        String gioiTinh = model.getValueAt(i, 4).toString();
        switch (gioiTinh) {
            case "Nam":
                cboGioiTinhNVHC.setSelectedIndex(0);
                break;
            case "Nữ":
                cboGioiTinhNVHC.setSelectedIndex(1);
                break;
        }
        txtDiaChiNVHC.setText(model.getValueAt(i, 5).toString());
        txtSDT.setText(model.getValueAt(i, 6).toString());
        String maPB = model.getValueAt(i, 7).toString();
        switch (maPB) {
            case "PB01":
                cboMaPBNVHC.setSelectedIndex(0);
                break;
            case "PB02":
                cboMaPBNVHC.setSelectedIndex(1);
                break;
            case "PB03":
                cboMaPBNVHC.setSelectedIndex(2);
                break;
            case "PB04":
                cboMaPBNVHC.setSelectedIndex(3);
                break;
        }
        String pb = model.getValueAt(i, 8).toString();
        switch (pb) {
            case "Ban quản lý":
                cboPhongBanNVHC.setSelectedIndex(0);
                break;
            case "Ban kế toán":
                cboPhongBanNVHC.setSelectedIndex(1);
                break;
        }
        txtLCB.setText(model.getValueAt(i, 9).toString());

        String hsl = model.getValueAt(i, 10).toString();
        switch (hsl) {
            case "1":
                cboHSL.setSelectedIndex(0);
                break;
            case "1.2":
                cboHSL.setSelectedIndex(1);
                break;
            case "1.4":
                cboHSL.setSelectedIndex(1);
                break;
            case "1.6":
                cboHSL.setSelectedIndex(1);
                break;
            case "2":
                cboHSL.setSelectedIndex(1);
                break;

        }

        byte[] img = (nvhcList().get(i).getImage());
        ImageIcon imageIcon = new ImageIcon(new ImageIcon(img).getImage().getScaledInstance(lblanh.getWidth(), lblanh.getHeight(), Image.SCALE_SMOOTH));
        lblanh.setIcon(imageIcon);
        person_image = img;

    }//GEN-LAST:event_jTableDSNVMouseClicked

    private void btnXoaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnXoaMouseClicked
        conn = cn.getConnection();

        String sql = "DELETE FROM NVHC WHERE maNV=?";

        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, txtMaNVHC.getText());
            MyDialog dlg = new MyDialog("Bạn có muốn xóa không", MyDialog.WARNING_DIALOG);
            if (dlg.getAction() == MyDialog.OK_OPTION) {

                pst.executeUpdate();
                new MyDialog("Xóa thành công", MyDialog.SUCCESS_DIALOG);
            }

            DefaultTableModel model = (DefaultTableModel) jTableDSNV.getModel();
            model.setRowCount(0);
            show_NVHC();
        } catch (SQLException ex) {
            Logger.getLogger(CapNhatNVHC.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnXoaMouseClicked

    private void btnSuaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSuaMouseClicked
        conn = cn.getConnection();

        String maNV = txtMaNVHC.getText();

        String sql = "UPDATE NVHC SET tenNV=?, CMND=?, ngaySinh =?, gioiTinh =?, diaChi =?, sDT =?, maPB =?, phongBan =?, luongCoBan =?, heSoLuong =?, images=? where maNV =? ";
        try {
            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, txtHoTenNVHC.getText());
            pst.setString(2, txtCMNDNVHC.getText());
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String date = sdf.format(txtNgaySinh.getDate());
            pst.setString(3, date);
            String gioiTinh;
            gioiTinh = cboGioiTinhNVHC.getSelectedItem().toString();
            pst.setString(4, gioiTinh);
            pst.setString(5, txtDiaChiNVHC.getText());
            pst.setString(6, txtSDT.getText());

            String maPB;
            maPB = cboMaPBNVHC.getSelectedItem().toString();
            pst.setString(7, maPB);
            String pb;
            pb = cboPhongBanNVHC.getSelectedItem().toString();
            pst.setString(8, pb);

            pst.setString(9, txtLCB.getText());
            String hsl;
            hsl = cboHSL.getSelectedItem().toString();
            pst.setString(10, hsl);

            byte[] img = person_image;
            pst.setBytes(11, img);

            pst.setString(12, txtMaNVHC.getText());

            pst.executeUpdate();
            DefaultTableModel model = (DefaultTableModel) jTableDSNV.getModel();
            model.setRowCount(0);
            show_NVHC();
            new MyDialog("Sửa thành công", MyDialog.SUCCESS_DIALOG);

        } catch (SQLException ex) {
            Logger.getLogger(CapNhatNVHC.class.getName()).log(Level.SEVERE, null, ex);
        }


    }//GEN-LAST:event_btnSuaMouseClicked

    private void btnThemMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnThemMouseEntered

    }//GEN-LAST:event_btnThemMouseEntered

    private void btnThemMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnThemMouseExited

    }//GEN-LAST:event_btnThemMouseExited

    private void btnThemMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnThemMousePressed

    }//GEN-LAST:event_btnThemMousePressed

    private void btnThemMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnThemMouseReleased

    }//GEN-LAST:event_btnThemMouseReleased

    private void pnlThemMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlThemMouseClicked

    }//GEN-LAST:event_pnlThemMouseClicked

    private void pnlThemMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlThemMouseEntered
        pnlThem.setBackground(new Color(245, 245, 245));
    }//GEN-LAST:event_pnlThemMouseEntered

    private void pnlThemMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlThemMouseExited
        pnlThem.setBackground(Color.WHITE);
    }//GEN-LAST:event_pnlThemMouseExited

    private void pnlThemMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlThemMousePressed
        pnlThem.setBackground(new Color(220, 220, 220));
    }//GEN-LAST:event_pnlThemMousePressed

    private void pnlThemMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlThemMouseReleased
        btnThem.setBackground(Color.WHITE);
    }//GEN-LAST:event_pnlThemMouseReleased

    private void btnchonanhMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnchonanhMouseClicked
        JFileChooser chooser = new JFileChooser();
        chooser.showOpenDialog(null);
        File f = chooser.getSelectedFile();
        filename = f.getAbsolutePath();
        ImageIcon imageIcon = new ImageIcon(new ImageIcon(filename).getImage().getScaledInstance(lblanh.getWidth(), lblanh.getHeight(), Image.SCALE_SMOOTH));
        lblanh.setIcon(imageIcon);
        try {
            File image = new File(filename);
            FileInputStream fis = new FileInputStream(image);
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            byte[] buf = new byte[1024];
            for (int readNum; (readNum = fis.read(buf)) != -1;) {
                bos.write(buf, 0, readNum);
            }
            person_image = bos.toByteArray();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_btnchonanhMouseClicked

    private void txtTimKiemKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTimKiemKeyReleased
        try {

            conn = cn.getConnection();
            String sql = "select *from NVHC where maNV =?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, txtTimKiem.getText());
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {

                String setma = rs.getString("maNV");
                txtMaNVHC.setText(setma);
                String setName = rs.getString("tenNV");
                txtHoTenNVHC.setText(setName);
                String setCMND = rs.getString("CMND");
                txtCMNDNVHC.setText(setCMND);
                txtNgaySinh.setDate(rs.getDate("ngaySinh"));

                String setGioiTinh = rs.getString("gioiTinh");
                switch (setGioiTinh) {
                    case "Nam":
                        cboGioiTinhNVHC.setSelectedIndex(0);
                        break;
                    case "Nữ":
                        cboGioiTinhNVHC.setSelectedIndex(1);
                        break;
                }
                String setDiaChi = rs.getString("diaChi");
                txtDiaChiNVHC.setText(setDiaChi);
                String setSDT = rs.getString("sDT");
                txtSDT.setText(setSDT);

                String setMaPB = rs.getString("maPB");
                switch (setMaPB) {
                    case "PB01":
                        cboMaPBNVHC.setSelectedIndex(0);
                        break;
                    case "PB02":
                        cboMaPBNVHC.setSelectedIndex(1);
                        break;
                    case "PB03":
                        cboMaPBNVHC.setSelectedIndex(2);
                        break;
                    case "PB04":
                        cboMaPBNVHC.setSelectedIndex(3);
                        break;
                }
                String setPB = rs.getString("phongBan");
                switch (setPB) {
                    case "Ban quản lý":
                        cboPhongBanNVHC.setSelectedIndex(0);
                        break;
                    case "Ban kế toán":
                        cboPhongBanNVHC.setSelectedIndex(1);
                        break;
                }
                String setLCB = rs.getString("luongCoBan");
                txtLCB.setText(setLCB);
                String setHSL = rs.getString("heSoLuong");
                switch (setHSL) {
                    case "1":
                        cboHSL.setSelectedIndex(0);
                        break;
                    case "1.2":
                        cboHSL.setSelectedIndex(1);
                        break;
                    case "1.4":
                        cboHSL.setSelectedIndex(1);
                        break;
                    case "1.6":
                        cboHSL.setSelectedIndex(1);
                        break;
                    case "2":
                        cboHSL.setSelectedIndex(1);
                        break;

                }
                byte[] img = rs.getBytes("images");
                ImageIcon imageIcon = new ImageIcon(new ImageIcon(img).getImage().getScaledInstance(lblanh.getWidth(), lblanh.getHeight(), Image.SCALE_SMOOTH));
                lblanh.setIcon(imageIcon);
                person_image = img;

            }

        } catch (SQLException ex) {
            Logger.getLogger(CapNhatNVHC.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_txtTimKiemKeyReleased

    private void txtTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTimKiemActionPerformed

    private void txtTimKiemFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtTimKiemFocusGained
        if (txtTimKiem.getText().equals("Tìm kiếm bằng mã NV")) {
            txtTimKiem.setText("");
            txtTimKiem.setForeground(Color.BLACK);
        } else {
            txtTimKiem.selectAll();
        }
    }//GEN-LAST:event_txtTimKiemFocusGained

    private void txtTimKiemFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtTimKiemFocusLost
        if (txtTimKiem.getText().equals("")) {
            txtTimKiem.setForeground(new Color(128, 128, 128));
            txtTimKiem.setText("Tìm kiếm bằng mã NV");
        }
    }//GEN-LAST:event_txtTimKiemFocusLost

    private void btnLamMoiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnLamMoiMouseClicked
        getLastMaNV();
        txtHoTenNVHC.setText("");
        txtCMNDNVHC.setText("");
        txtNgaySinh.setDate(null);
        cboGioiTinhNVHC.setSelectedIndex(-1);
        txtDiaChiNVHC.setText("");
        txtSDT.setText("");
        cboMaPBNVHC.setSelectedIndex(-1);
        cboPhongBanNVHC.setSelectedIndex(-1);
        cboHSL.setSelectedIndex(-1);

        lblanh.setIcon(null);
    }//GEN-LAST:event_btnLamMoiMouseClicked

    private void txtLCBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtLCBActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtLCBActionPerformed

    private void jTableDSNVMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableDSNVMouseReleased
        if (evt.getButton() == MouseEvent.BUTTON3) {
            //if(evt.isPopupTrigger()&& jTableDSNV.getSelectedRow()!=0){
            jPopupMenu2.show(evt.getComponent(), evt.getX(), evt.getY());
            // }
        }

    }//GEN-LAST:event_jTableDSNVMouseReleased

    private void jMenuItemxoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemxoaActionPerformed
        conn = cn.getConnection();
        int i = jTableDSNV.getSelectedRow();
        TableModel model = jTableDSNV.getModel();
        String maNV = model.getValueAt(i, 0).toString();
        String sql = "DELETE FROM NVHC WHERE maNV=?";

        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, maNV);
            MyDialog dlg = new MyDialog("Bạn có muốn xóa không", MyDialog.WARNING_DIALOG);
            if (dlg.getAction() == MyDialog.OK_OPTION) {

                pst.executeUpdate();
                new MyDialog("Xóa thành công", MyDialog.SUCCESS_DIALOG);
            }

            DefaultTableModel models = (DefaultTableModel) jTableDSNV.getModel();
            models.setRowCount(0);
            show_NVHC();
        } catch (SQLException ex) {
            Logger.getLogger(CapNhatNVHC.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jMenuItemxoaActionPerformed

    private void cboHSLActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboHSLActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboHSLActionPerformed

    public void getLastMaNV() {
        try {

            conn = cn.getConnection();
            String sql = "select max(maNV) as MANV from NVHC";
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            rs.next();
            rs.getString("MANV");
            if (rs.getString("MANV") == null) {
                txtMaNVHC.setText("NV001");
            } else {
                Long manv = Long.parseLong(rs.getString("MANV").substring(2, rs.getString("MANV").length()));
                manv++;
                txtMaNVHC.setText("NV" + String.format("%03d", manv));
            }
        } catch (SQLException ex) {
            Logger.getLogger(CapNhatNVHC.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel btnLamMoi;
    private javax.swing.JLabel btnSua;
    private javax.swing.JLabel btnThem;
    private javax.swing.JLabel btnXoa;
    private javax.swing.JButton btnchonanh;
    private javax.swing.JComboBox<String> cboGioiTinhNVHC;
    private javax.swing.JComboBox<String> cboHSL;
    private javax.swing.JComboBox<String> cboMaPBNVHC;
    private javax.swing.JComboBox<String> cboPhongBanNVHC;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JMenuItem jMenuItemxoa;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPopupMenu jPopupMenu2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JTable jTableDSNV;
    private javax.swing.JLabel lblCMNDNVHC;
    private javax.swing.JLabel lblDiaChiNVHC;
    private javax.swing.JLabel lblGioiTinhNVHC;
    private javax.swing.JLabel lblHoTenNVHC;
    private javax.swing.JLabel lblMaNVHC;
    private javax.swing.JLabel lblMaPB;
    private javax.swing.JLabel lblNgaySinhNVHC;
    private javax.swing.JLabel lblNgaySinhNVHC1;
    private javax.swing.JLabel lblNgaySinhNVHC2;
    private javax.swing.JLabel lblPhongBanNVHC;
    private javax.swing.JLabel lblanh;
    private javax.swing.JPanel pnlThem;
    private javax.swing.JTextField txtCMNDNVHC;
    private javax.swing.JTextField txtDiaChiNVHC;
    private javax.swing.JTextField txtHoTenNVHC;
    private javax.swing.JTextField txtLCB;
    private javax.swing.JTextField txtMaNVHC;
    private com.toedter.calendar.JDateChooser txtNgaySinh;
    private javax.swing.JTextField txtSDT;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
