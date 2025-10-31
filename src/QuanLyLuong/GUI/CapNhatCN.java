package QuanLyLuong.GUI;

import xulysukien.excel;
import custom.MyDialog;
import QuanLyLuong.DTO.CongNhan;
import custom.XuLyFileExcel;
import custom.MyTable;
import QuanLyLuongQuanAoPoLa.ConnectSQL;
import QuanLyLuong_BUS.CN_Bus;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.MouseEvent;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

public class CapNhatCN extends javax.swing.JPanel {

    String filename = null;
    byte[] person_image = null;

    ConnectSQL cn = new ConnectSQL();
    Connection conn;
    ResultSet rs;

    public CapNhatCN() {
        initComponents();
        show_CN();
        getLastMaCN();
    }

    public ArrayList<CongNhan> cnList() {
        SimpleDateFormat df = new SimpleDateFormat("dd-mm-yyyy");
        ArrayList<CongNhan> cnList = new ArrayList<>();
        try {
            conn = cn.getConnection();
            String sql = "select *from CN";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            CongNhan cn;
            while (rs.next()) {

                cn = new CongNhan(rs.getString("maCN"), rs.getString("tenCN"), rs.getString("CMND"), rs.getString("ngaySinh"),
                        rs.getString("gioiTinh"), rs.getString("diaChi"), rs.getString("sDT"),
                        rs.getString("luongcb"), rs.getString("phuCap"), rs.getBytes("images"));
                cnList.add(cn);
            }
        } catch (Exception e) {
        }
        return cnList;
    }

    public void show_CN() {
        ArrayList<CongNhan> list = cnList();
        DefaultTableModel model = (DefaultTableModel) jTableDSCN.getModel();
        Object[] row = new Object[10];
        for (int i = 0; i < list.size(); i++) {
            row[0] = list.get(i).getMaCN();
            row[1] = list.get(i).getTenCN();
            row[2] = list.get(i).getCMND();
            row[3] = list.get(i).getNgaySinh();
            row[4] = list.get(i).getGioiTinh();
            row[5] = list.get(i).getDiaChi();
            row[6] = list.get(i).getsDT();
            row[7] = list.get(i).getLuongcb();
            row[8] = list.get(i).getPhuCap();
            model.addRow(row);
        }
    }

    public boolean checkMaCN(String maCN) {
        PreparedStatement st;
        ResultSet rs;
        boolean maCN_exit = false;
        String query = "select *from CN where maCN = ?";

        try {
            st = ConnectSQL.getConnection().prepareStatement(query);
            st.setString(1, maCN);
            rs = st.executeQuery();

            if (rs.next()) {
                maCN_exit = true;
                new MyDialog("Không được trùng mã công nhân", MyDialog.ERROR_DIALOG);
            }
        } catch (SQLException ex) {

        }
        return maCN_exit;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPopupMenu2 = new javax.swing.JPopupMenu();
        jMenuItemxoa = new javax.swing.JMenuItem();
        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        lblMaNVHC = new javax.swing.JLabel();
        txtMaCN = new javax.swing.JTextField();
        txtHoTenCN = new javax.swing.JTextField();
        lblHoTenNVHC = new javax.swing.JLabel();
        lblCMNDNVHC = new javax.swing.JLabel();
        txtCMNDCN = new javax.swing.JTextField();
        lblNgaySinhNVHC = new javax.swing.JLabel();
        txtNgaySinhCN = new com.toedter.calendar.JDateChooser();
        lblGioiTinhNVHC = new javax.swing.JLabel();
        cboGioiTinhCN = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        txtSDT = new javax.swing.JTextField();
        lblDiaChiNVHC = new javax.swing.JLabel();
        txtDiaChiCN = new javax.swing.JTextField();
        txtPhuCapCN = new javax.swing.JTextField();
        lblPhuCapNVHC = new javax.swing.JLabel();
        lblLCBNVHC = new javax.swing.JLabel();
        txtLCBCN = new javax.swing.JTextField();
        btnchonanh = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        lblanh = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        lblsua = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        btnXoa = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        btnThem = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        jPanel7 = new javax.swing.JPanel();
        btnLamMoi = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        jSeparator3 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTableDSCN = new MyTable();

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
        jLabel1.setText("CẬP NHẬTCÔNG NHÂN");
        jLabel1.setOpaque(true);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thông tin công nhân", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 12), new java.awt.Color(0, 51, 255))); // NOI18N

        lblMaNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblMaNVHC.setText("Mã CN");

        txtMaCN.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtMaCN.setEnabled(false);

        txtHoTenCN.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        lblHoTenNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblHoTenNVHC.setText("Họ tên");

        lblCMNDNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblCMNDNVHC.setText("CMND");

        txtCMNDCN.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        lblNgaySinhNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblNgaySinhNVHC.setText("Ngày sinh");

        txtNgaySinhCN.setDateFormatString("dd/MM/yyyy");
        txtNgaySinhCN.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        lblGioiTinhNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblGioiTinhNVHC.setText("Giới tính");

        cboGioiTinhCN.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nam", "Nữ", " " }));
        cboGioiTinhCN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboGioiTinhCNActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel2.setText("SĐT");

        txtSDT.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        lblDiaChiNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblDiaChiNVHC.setText("Địa chỉ");

        txtDiaChiCN.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtDiaChiCN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDiaChiCNActionPerformed(evt);
            }
        });

        txtPhuCapCN.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtPhuCapCN.setEnabled(false);
        txtPhuCapCN.setText("200000");

        lblPhuCapNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblPhuCapNVHC.setText("Phụ cấp");

        lblLCBNVHC.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblLCBNVHC.setText("Lương cơ bản");

        txtLCBCN.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtLCBCN.setText("3000000");
        txtLCBCN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtLCBCNActionPerformed(evt);
            }
        });

        btnchonanh.setText("Chọn ảnh");
        btnchonanh.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnchonanhMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addComponent(lblanh, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblanh, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addComponent(btnchonanh)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 81, Short.MAX_VALUE)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNgaySinhNVHC)
                            .addComponent(lblCMNDNVHC))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(13, 13, 13)
                                .addComponent(txtCMNDCN, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtNgaySinhCN, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblHoTenNVHC)
                            .addComponent(lblMaNVHC))
                        .addGap(37, 37, 37)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtHoTenCN)
                            .addComponent(txtMaCN, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(90, 90, 90)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDiaChiNVHC)
                    .addComponent(jLabel2)
                    .addComponent(lblGioiTinhNVHC)
                    .addComponent(lblLCBNVHC))
                .addGap(45, 45, 45)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(txtSDT, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtDiaChiCN, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtLCBCN, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 302, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addComponent(cboGioiTinhCN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(41, 41, 41)
                        .addComponent(lblPhuCapNVHC)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtPhuCapCN, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(178, 178, 178))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txtSDT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(16, 16, 16)
                                .addComponent(txtDiaChiCN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(21, 21, 21)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(cboGioiTinhCN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblPhuCapNVHC)
                                    .addComponent(txtPhuCapCN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(lblMaNVHC)
                                    .addComponent(txtMaCN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel2))
                                .addGap(16, 16, 16)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(lblHoTenNVHC)
                                    .addComponent(txtHoTenCN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblDiaChiNVHC))
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(21, 21, 21)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(txtCMNDCN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lblCMNDNVHC)))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(18, 18, 18)
                                        .addComponent(lblGioiTinhNVHC)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 24, Short.MAX_VALUE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtNgaySinhCN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lblNgaySinhNVHC))
                                        .addGap(6, 6, 6))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(lblLCBNVHC)
                                        .addComponent(txtLCBCN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(57, 183, Short.MAX_VALUE)
                        .addComponent(btnchonanh)))
                .addContainerGap())
        );

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Chức năng", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 12), java.awt.Color.blue)); // NOI18N

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        lblsua.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblsua.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/sua.png"))); // NOI18N
        lblsua.setText("        Sửa");
        lblsua.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblsuaMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblsua, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblsua, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        btnThem.setBackground(new java.awt.Color(0, 204, 204));
        btnThem.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnThem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/logothem (1).png"))); // NOI18N
        btnThem.setText("       Thêm");
        btnThem.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnThemMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnThem, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator1.setToolTipText("");

        jSeparator2.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));

        btnLamMoi.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnLamMoi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/sua.png"))); // NOI18N
        btnLamMoi.setText("    Làm mới");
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
                .addContainerGap()
                .addComponent(btnLamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnLamMoi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        txtTimKiem.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtTimKiem.setText("Tìm kiếm bằng mã CN");
        txtTimKiem.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtTimKiemFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtTimKiemFocusLost(evt);
            }
        });
        txtTimKiem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtTimKiemKeyReleased(evt);
            }
        });

        jSeparator3.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jSeparator4.setOrientation(javax.swing.SwingConstants.VERTICAL);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(177, 177, 177))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator2)
            .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTimKiem, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(13, 13, 13))
            .addComponent(jSeparator3)
            .addComponent(jSeparator4, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        jLabel5.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(51, 51, 255));
        jLabel5.setText("Danh sách công nhân");

        jTableDSCN.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã CN", "Họ tên", "CMND", "Ngày sinh", "Giới tính", "Địa chỉ", "SDT", "Lương CB", "Phụ cấp"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableDSCN.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableDSCNMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jTableDSCNMouseReleased(evt);
            }
        });
        jScrollPane2.setViewportView(jTableDSCN);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 1258, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(jLabel5)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 507, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(355, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cboGioiTinhCNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboGioiTinhCNActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboGioiTinhCNActionPerformed

    private void txtDiaChiCNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDiaChiCNActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDiaChiCNActionPerformed

    private void txtLCBCNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtLCBCNActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtLCBCNActionPerformed

    private void btnThemMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnThemMouseClicked
        CN_Bus check = new CN_Bus();
        conn = cn.getConnection();
        String maCN = txtMaCN.getText();
        if (!checkMaCN(maCN) && !check.checkTxt(txtSDT.getText(), txtDiaChiCN.getText(), txtHoTenCN.getText(), txtCMNDCN.getText(), txtNgaySinhCN.getDate(), person_image)) {
            String sql = "insert into CN(maCN,tenCN,CMND,ngaySinh,gioiTinh,diaChi,sDT,luongcb,phuCap,images) values(?,?,?,?,?,?,?,?,?,?)";
            try {
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, txtMaCN.getText());
                pst.setString(2, txtHoTenCN.getText());
                pst.setString(3, txtCMNDCN.getText());
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                String date = sdf.format(txtNgaySinhCN.getDate());
                pst.setString(4, date);
                String gioiTinh;
                gioiTinh = cboGioiTinhCN.getSelectedItem().toString();
                pst.setString(5, gioiTinh);
                pst.setString(6, txtDiaChiCN.getText());
                pst.setString(7, txtSDT.getText());
                pst.setString(8, txtLCBCN.getText());
                pst.setString(9, txtPhuCapCN.getText());
                pst.setBytes(10, person_image);
                pst.executeUpdate();
                DefaultTableModel model = (DefaultTableModel) jTableDSCN.getModel();
                model.setRowCount(0);
                show_CN();
                new MyDialog("thêm thành công!", MyDialog.SUCCESS_DIALOG);
                getLastMaCN();

            } catch (SQLException ex) {
                Logger.getLogger(CapNhatCN.class.getName()).log(Level.SEVERE, null, ex);

            }
        }


    }//GEN-LAST:event_btnThemMouseClicked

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

    private void lblsuaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblsuaMouseClicked

        conn = cn.getConnection();
        String maCN = txtMaCN.getText();

        String sql = "UPDATE CN SET tenCN=?, CMND=?, ngaySinh =?, gioiTinh =?, diaChi =?, sDT =?, luongcb =?, phuCap =?, images =? where maCN =? ";
        try {
            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, txtHoTenCN.getText());
            pst.setString(2, txtCMNDCN.getText());
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String date = sdf.format(txtNgaySinhCN.getDate());
            pst.setString(3, date);
            String gioiTinh;
            gioiTinh = cboGioiTinhCN.getSelectedItem().toString();
            pst.setString(4, gioiTinh);
            pst.setString(5, txtDiaChiCN.getText());
            pst.setString(6, txtSDT.getText());
            pst.setString(7, txtLCBCN.getText());
            pst.setString(8, txtPhuCapCN.getText());
            pst.setBytes(9, person_image);
            pst.setString(10, txtMaCN.getText());

            pst.executeUpdate();
            DefaultTableModel model = (DefaultTableModel) jTableDSCN.getModel();
            model.setRowCount(0);
            show_CN();
            new MyDialog("Sửa thành công", MyDialog.SUCCESS_DIALOG);

        } catch (SQLException ex) {
            Logger.getLogger(CapNhatCN.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void btnSuaMouseClicked(java.awt.event.MouseEvent evt) {


    }//GEN-LAST:event_lblsuaMouseClicked

    private void jTableDSCNMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableDSCNMouseClicked
        int i = jTableDSCN.getSelectedRow();
        TableModel model = jTableDSCN.getModel();
        txtMaCN.setText(model.getValueAt(i, 0).toString());
        txtHoTenCN.setText(model.getValueAt(i, 1).toString());
        txtCMNDCN.setText(model.getValueAt(i, 2).toString());
        try {
            int srow = jTableDSCN.getSelectedRow();
            Date date = new SimpleDateFormat("yyyy-MM-dd").parse((String) model.getValueAt(srow, 3));
            txtNgaySinhCN.setDate(date);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        String gioiTinh = model.getValueAt(i, 4).toString();
        switch (gioiTinh) {
            case "Nam":
                cboGioiTinhCN.setSelectedIndex(0);
                break;
            case "Nữ":
                cboGioiTinhCN.setSelectedIndex(1);
                break;
        }
        txtDiaChiCN.setText(model.getValueAt(i, 5).toString());
        txtSDT.setText(model.getValueAt(i, 6).toString());

        txtLCBCN.setText(model.getValueAt(i, 7).toString());
        txtPhuCapCN.setText(model.getValueAt(i, 8).toString());
        byte[] img = (cnList().get(i).getPicture());
        ImageIcon imageIcon = new ImageIcon(new ImageIcon(img).getImage().getScaledInstance(lblanh.getWidth(), lblanh.getHeight(), Image.SCALE_SMOOTH));
        lblanh.setIcon(imageIcon);
    }//GEN-LAST:event_jTableDSCNMouseClicked

    private void btnXoaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnXoaMouseClicked
        conn = cn.getConnection();

        String sql = "DELETE FROM CN WHERE maCN=?";

        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, txtMaCN.getText());
            MyDialog dlg = new MyDialog("Bạn có muốn xóa không", MyDialog.WARNING_DIALOG);
            if (dlg.getAction() == MyDialog.OK_OPTION) {

                pst.executeUpdate();
                new MyDialog("Xóa thành công", MyDialog.SUCCESS_DIALOG);
            }
            DefaultTableModel model = (DefaultTableModel) jTableDSCN.getModel();
            model.setRowCount(0);
            show_CN();
            getLastMaCN();
        } catch (SQLException ex) {
            Logger.getLogger(CapNhatCN.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnXoaMouseClicked

    private void btnLamMoiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnLamMoiMouseClicked
        getLastMaCN();
        txtHoTenCN.setText("");
        txtCMNDCN.setText("");
        txtNgaySinhCN.setDate(null);
        cboGioiTinhCN.setSelectedIndex(-1);
        txtDiaChiCN.setText("");
        txtSDT.setText("");

        lblanh.setIcon(null);
    }//GEN-LAST:event_btnLamMoiMouseClicked

    private void txtTimKiemFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtTimKiemFocusGained
        if (txtTimKiem.getText().equals("Tìm kiếm bằng mã CN")) {
            txtTimKiem.setText("");
            txtTimKiem.setForeground(Color.BLACK);
        } else {
            txtTimKiem.selectAll();
        }
    }//GEN-LAST:event_txtTimKiemFocusGained

    private void txtTimKiemFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtTimKiemFocusLost
        if (txtTimKiem.getText().equals("")) {
            txtTimKiem.setForeground(new Color(128, 128, 128));
            txtTimKiem.setText("Tìm kiếm bằng mã CN");
        }
    }//GEN-LAST:event_txtTimKiemFocusLost

    private void txtTimKiemKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTimKiemKeyReleased
        try {

            conn = cn.getConnection();
            String sql = "select *from CN where maCN =?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, txtTimKiem.getText());
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {

                String setma = rs.getString("maCN");
                txtMaCN.setText(setma);
                String setName = rs.getString("tenCN");
                txtHoTenCN.setText(setName);
                String setCMND = rs.getString("CMND");
                txtCMNDCN.setText(setCMND);
                txtNgaySinhCN.setDate(rs.getDate("ngaySinh"));

                String setGioiTinh = rs.getString("gioiTinh");
                switch (setGioiTinh) {
                    case "Nam":
                        cboGioiTinhCN.setSelectedIndex(0);
                        break;
                    case "Nữ":
                        cboGioiTinhCN.setSelectedIndex(1);
                        break;
                }
                String setDiaChi = rs.getString("diaChi");
                txtDiaChiCN.setText(setDiaChi);
                String setSDT = rs.getString("sDT");
                txtSDT.setText(setSDT);

                String setLCB = rs.getString("luongcb");
                txtLCBCN.setText(setLCB);
                String setPhuCap = rs.getString("phuCap");
                txtPhuCapCN.setText(setPhuCap);
                byte[] img = rs.getBytes("images");
                ImageIcon imageIcon = new ImageIcon(new ImageIcon(img).getImage().getScaledInstance(lblanh.getWidth(), lblanh.getHeight(), Image.SCALE_SMOOTH));
                lblanh.setIcon(imageIcon);
                person_image = img;

            }

        } catch (SQLException ex) {
            Logger.getLogger(CapNhatNVHC.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_txtTimKiemKeyReleased

    private void jMenuItemxoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemxoaActionPerformed
        conn = cn.getConnection();
        int i = jTableDSCN.getSelectedRow();
        TableModel model = jTableDSCN.getModel();
        String maCN = model.getValueAt(i, 0).toString();
        String sql = "DELETE FROM CN WHERE maCN=?";

        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, maCN);
            MyDialog dlg = new MyDialog("Bạn có muốn xóa không", MyDialog.WARNING_DIALOG);
            if (dlg.getAction() == MyDialog.OK_OPTION) {

                pst.executeUpdate();
                new MyDialog("Xóa thành công", MyDialog.SUCCESS_DIALOG);
            }

            DefaultTableModel models = (DefaultTableModel) jTableDSCN.getModel();
            models.setRowCount(0);
            show_CN();
        } catch (SQLException ex) {
            Logger.getLogger(CapNhatNVHC.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jMenuItemxoaActionPerformed

    private void jTableDSCNMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableDSCNMouseReleased
        if (evt.getButton() == MouseEvent.BUTTON3) {
            //if(evt.isPopupTrigger()&& jTableDSNV.getSelectedRow()!=0){
            jPopupMenu2.show(evt.getComponent(), evt.getX(), evt.getY());
            // }
        }

    }//GEN-LAST:event_jTableDSCNMouseReleased

    public void getLastMaCN() {
        try {

            conn = cn.getConnection();
            String sql = "select max(maCN) as MACN from CN";
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            rs.next();
            rs.getString("MACN");
            if (rs.getString("MACN") == null) {
                txtMaCN.setText("CN001");
            } else {
                Long macn = Long.parseLong(rs.getString("MACN").substring(2, rs.getString("MACN").length()));
                macn++;
                txtMaCN.setText("CN" + String.format("%03d", macn));
            }
        } catch (SQLException ex) {
            Logger.getLogger(CapNhatNVHC.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel btnLamMoi;
    private javax.swing.JLabel btnThem;
    private javax.swing.JLabel btnXoa;
    private javax.swing.JButton btnchonanh;
    private javax.swing.JComboBox<String> cboGioiTinhCN;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JMenuItem jMenuItemxoa;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPopupMenu jPopupMenu2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JTable jTableDSCN;
    private javax.swing.JLabel lblCMNDNVHC;
    private javax.swing.JLabel lblDiaChiNVHC;
    private javax.swing.JLabel lblGioiTinhNVHC;
    private javax.swing.JLabel lblHoTenNVHC;
    private javax.swing.JLabel lblLCBNVHC;
    private javax.swing.JLabel lblMaNVHC;
    private javax.swing.JLabel lblNgaySinhNVHC;
    private javax.swing.JLabel lblPhuCapNVHC;
    private javax.swing.JLabel lblanh;
    private javax.swing.JLabel lblsua;
    private javax.swing.JTextField txtCMNDCN;
    private javax.swing.JTextField txtDiaChiCN;
    private javax.swing.JTextField txtHoTenCN;
    private javax.swing.JTextField txtLCBCN;
    private javax.swing.JTextField txtMaCN;
    private com.toedter.calendar.JDateChooser txtNgaySinhCN;
    private javax.swing.JTextField txtPhuCapCN;
    private javax.swing.JTextField txtSDT;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
