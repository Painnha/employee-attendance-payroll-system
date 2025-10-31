/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package QuanLyLuong.GUI;

import QuanLyLuong.DTO.ChamCongCN_DTO;
import custom.MyTable;
import xulysukien.inPhieuLuongCN;
import custom.XuLyFileExcel;
import QuanLyLuong.DTO.ChamCongNhanVienHanhChinh;
import QuanLyLuong.DTO.NhanVienHanhChinh;
import java.util.ArrayList;
import QuanLyLuong.DTO.CongNhan;
import QuanLyLuongQuanAoPoLa.ConnectSQL;
import custom.MyDialog;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import QuanLyLuong.DTO.LuongCN_DTO;
import java.awt.event.MouseEvent;
import xulysukien.xemchitietchamcongCN;

/**
 *
 * @author Admin
 */
public class LuongCN extends javax.swing.JPanel {

    private CapNhatCN capnhatCN = new CapNhatCN();
    private ArrayList<CongNhan> listCongNhan = null;

    ConnectSQL cn = new ConnectSQL();
    Connection conn;
    ResultSet rs;

    /**
     * Creates new form ChamCongNVHC
     */
    public LuongCN() {
        initComponents();
        show_CongNhan();
        show_BangLuong();
        getLastMaLuong();

    }

    public ArrayList<ChamCongCN_DTO> cccnList() {
        int i = jTableTinhluong.getSelectedRow();
        TableModel model = jTableTinhluong.getModel();
        String maCN = model.getValueAt(i, 1).toString();
        String thang = model.getValueAt(i, 5).toString();
        String nam = model.getValueAt(i, 6).toString();
        int namkt = Integer.parseInt(nam);
        int thangcong = Integer.parseInt(thang);
        int thangkt = thangcong + 1;
        if (thangkt > 12) {
            thangkt = 1;
            namkt = namkt + 1;
        }
        String thangBD = nam + "-" + thang + "-02";
        String thangKT = namkt + "-" + thangkt + "-01";
        ArrayList<ChamCongCN_DTO> cccnList = new ArrayList<>();
        try {
            conn = cn.getConnection();
            String sql = "select *from ChamCongCN where maCN=? and ngayCham BETWEEN CAST(? AS DATE) AND CAST(? AS DATE) ";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, maCN);
            pst.setString(2, thangBD);
            pst.setString(3, thangKT);

            pst.executeUpdate();
            ChamCongCN_DTO cccn;
            while (rs.next()) {
                cccn = new ChamCongCN_DTO(rs.getString("maCN"), rs.getString("tenCN"), rs.getString("maChamCong"), rs.getString("tenSP"), rs.getString("tenCongDoan"), rs.getFloat("donGia"), rs.getString("ngayCham"), rs.getString("caLam"), rs.getString("gioLam"), rs.getInt("soLuongHoanThanh"), rs.getInt("soTiengLamViec"), rs.getFloat("luongSanPham"), rs.getFloat("nangXuat"));

                cccnList.add(cccn);
            }
        } catch (Exception e) {
        }
        return cccnList;
    }

    public ArrayList<LuongCN_DTO> lcnList() {
        ArrayList<LuongCN_DTO> lcnList = new ArrayList<>();
        try {
            conn = cn.getConnection();
            String sql = "select *from luongCN";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            LuongCN_DTO lcn;
            while (rs.next()) {
                lcn = new LuongCN_DTO(rs.getString("maLuong"), rs.getString("maCN"), rs.getString("tenCN"), rs.getFloat("luongCB"), rs.getFloat("phuCap"), rs.getString("thang"), rs.getString("nam"), rs.getFloat("luong"), rs.getInt("soLuongCongHoanThanh"), rs.getFloat("thucLanh"));
                lcnList.add(lcn);
            }
        } catch (Exception e) {
        }
        return lcnList;
    }

    public void show_BangLuong() {
        ArrayList<LuongCN_DTO> list = lcnList();
        DefaultTableModel model = (DefaultTableModel) jTableTinhluong.getModel();
        Object[] row = new Object[10];
        for (int i = 0; i < list.size(); i++) {

            row[0] = list.get(i).getMaLuong();
            row[1] = list.get(i).getMaCN();
            row[2] = list.get(i).getTenCN();
            row[3] = list.get(i).getLuongCB();
            row[4] = list.get(i).getPhuCap();
            row[5] = list.get(i).getThang();
            row[6] = list.get(i).getNam();
            row[7] = list.get(i).getLuong();
            row[8] = list.get(i).getSoLuongCongHoanThanh();
            row[9] = list.get(i).getThucLanh();

            model.addRow(row);
        }
    }

    public void show_CongNhan() {
        this.listCongNhan = capnhatCN.cnList();
        DefaultTableModel model = (DefaultTableModel) jTableCN.getModel();
        Object[] row = new Object[4];
        for (int i = 0; i < listCongNhan.size(); i++) {
            row[0] = listCongNhan.get(i).getMaCN();
            row[1] = listCongNhan.get(i).getTenCN();
            row[2] = listCongNhan.get(i).getLuongcb();
            row[3] = listCongNhan.get(i).getPhuCap();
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
        txtMaLuongCN = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtLuongCN = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtMaCN = new javax.swing.JTextField();
        cboThang = new javax.swing.JComboBox<>();
        txtNam = new javax.swing.JTextField();
        txtTenCN = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txtluongcb = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        txtPhuCap = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableCN = new MyTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTableTinhluong = new MyTable();
        jPanel5 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        btnTinhLuong = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel11 = new javax.swing.JLabel();
        jSeparator4 = new javax.swing.JSeparator();
        btnxuatfile = new javax.swing.JLabel();
        btnxuatfile1 = new javax.swing.JLabel();
        jSeparator5 = new javax.swing.JSeparator();
        jLabel13 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();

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
        jLabel1.setForeground(new java.awt.Color(51, 51, 255));
        jLabel1.setText("TÍNH LƯƠNG CÔNG NHÂN");
        jLabel1.setOpaque(true);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thông tin công nhân", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 12), new java.awt.Color(0, 51, 255))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel2.setText("Mã CN");

        jLabel3.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel3.setText("Tháng");

        jSeparator1.setBackground(new java.awt.Color(204, 204, 204));
        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jLabel4.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel4.setText("Tên công nhân");

        jLabel5.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel5.setText("Mã lương");

        txtMaLuongCN.setEnabled(false);
        txtMaLuongCN.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        jLabel6.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel6.setText("Thực lãnh");

        txtLuongCN.setEnabled(false);
        txtLuongCN.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtLuongCN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtLuongCNActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel7.setText("Năm");

        txtMaCN.setEnabled(false);
        txtMaCN.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        cboThang.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        cboThang.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", " " }));

        txtNam.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtNam.setText("2022");

        txtTenCN.setEnabled(false);
        txtTenCN.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        jLabel10.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel10.setText("Lương cơ bản");

        txtluongcb.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N

        jLabel14.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel14.setText("Phụ cấp");

        txtPhuCap.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtPhuCap.setText("200000");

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
                    .addComponent(jLabel14))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtMaCN)
                    .addComponent(txtNam)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(cboThang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel10))
                    .addComponent(txtPhuCap))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtluongcb, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtMaLuongCN, javax.swing.GroupLayout.DEFAULT_SIZE, 158, Short.MAX_VALUE)
                    .addComponent(txtLuongCN)
                    .addComponent(txtTenCN))
                .addContainerGap(82, Short.MAX_VALUE))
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
                            .addComponent(txtMaCN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel3)
                                .addComponent(cboThang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtluongcb))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtTenCN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(21, 21, 21)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtMaLuongCN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(txtNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel14)
                            .addComponent(txtPhuCap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(22, 22, 22))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(txtLuongCN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        jTableCN.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã công nhân", "Tên công nhân", "Lương cơ bản", "Phụ cấp"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, true, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableCN.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableCNMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTableCN);

        jTableTinhluong.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã lương", "Mã CN", "Tên CN", "Lương CB", "Phụ Cấp", "Tháng", "Năm", "Lương", "Số lượng công hoàn thành", "Thực lãnh"
            }
        ));
        jTableTinhluong.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableTinhluongMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jTableTinhluongMouseReleased(evt);
            }
        });
        jScrollPane2.setViewportView(jTableTinhluong);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Chức năng", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 12), java.awt.Color.blue)); // NOI18N

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel9.setBackground(new java.awt.Color(204, 0, 255));
        jLabel9.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/reset (1).png"))); // NOI18N
        jLabel9.setText("Làm mới");
        jLabel9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel9MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 116, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        btnTinhLuong.setBackground(new java.awt.Color(0, 204, 204));
        btnTinhLuong.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnTinhLuong.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/logothem (1).png"))); // NOI18N
        btnTinhLuong.setText("Tính lương");
        btnTinhLuong.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnTinhLuongMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addComponent(btnTinhLuong, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnTinhLuong, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jSeparator2.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator2.setToolTipText("");

        jSeparator3.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jLabel11.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/xoaaa.png"))); // NOI18N
        jLabel11.setText("Xóa");
        jLabel11.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel11MouseClicked(evt);
            }
        });

        jSeparator4.setOrientation(javax.swing.SwingConstants.VERTICAL);

        btnxuatfile.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnxuatfile.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/excel (1).png"))); // NOI18N
        btnxuatfile.setText("Xuất file exel");
        btnxuatfile.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnxuatfileMouseClicked(evt);
            }
        });

        btnxuatfile1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnxuatfile1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/in (1).png"))); // NOI18N
        btnxuatfile1.setText("In");
        btnxuatfile1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnxuatfile1MouseClicked(evt);
            }
        });

        jSeparator5.setOrientation(javax.swing.SwingConstants.VERTICAL);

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
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(115, 115, 115)
                .addComponent(jSeparator5, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnxuatfile, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel5Layout.createSequentialGroup()
                    .addGap(424, 424, 424)
                    .addComponent(btnxuatfile1, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(870, Short.MAX_VALUE)))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator3)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jSeparator2, javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jSeparator4, javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(btnxuatfile, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 5, Short.MAX_VALUE))
            .addComponent(jSeparator5, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel5Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(btnxuatfile1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addContainerGap()))
        );

        jLabel13.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(51, 51, 255));
        jLabel13.setText("Danh sách chi tiết");

        jLabel15.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(0, 0, 255));
        jLabel15.setText("Danh sách tính lương");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel13)
                            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel15)
                                .addContainerGap(521, Short.MAX_VALUE))
                            .addComponent(jScrollPane1)))))
            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel15)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel13)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 525, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(530, 530, 530))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtLuongCNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtLuongCNActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtLuongCNActionPerformed

    private void jTableCNMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableCNMouseClicked
        int i = jTableCN.getSelectedRow();
        TableModel model = jTableCN.getModel();
        txtMaCN.setText(model.getValueAt(i, 0).toString());
        txtTenCN.setText(model.getValueAt(i, 1).toString());
        txtluongcb.setText(model.getValueAt(i, 2).toString());
        txtPhuCap.setText(model.getValueAt(i, 3).toString());
    }//GEN-LAST:event_jTableCNMouseClicked

    private void btnTinhLuongMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnTinhLuongMouseClicked

        conn = cn.getConnection();
        if (!checktt()) {
            String sql = "insert into luongCN(maLuong,maCN,tenCN,luongCB,phuCap,thang,nam,luong,soLuongCongHoanThanh,thucLanh) values(?,?,?,?,?,?,?,?,?,?)";
            try {
                PreparedStatement pst = conn.prepareStatement(sql);

                pst.setString(1, txtMaLuongCN.getText());
                pst.setString(2, txtMaCN.getText());
                pst.setString(3, txtTenCN.getText());
                pst.setString(4, txtluongcb.getText());
                pst.setString(5, txtPhuCap.getText());

                String thang;
                thang = cboThang.getSelectedItem().toString();
                pst.setString(6, thang);

                pst.setString(7, txtNam.getText());
                pst.setString(8, Float.toString(luong()));
                pst.setString(9, Integer.toString(getTongSoCongHoanThanh()));
                pst.setString(10, Float.toString(getThucLanh()));

                pst.executeUpdate();
                DefaultTableModel model = (DefaultTableModel) jTableTinhluong.getModel();
                model.setRowCount(0);
                show_BangLuong();
                new MyDialog("Tinh luong thành công", MyDialog.SUCCESS_DIALOG);

            } catch (SQLException ex) {
                Logger.getLogger(CapNhatNVHC.class.getName()).log(Level.SEVERE, null, ex);

            }
        }

    }//GEN-LAST:event_btnTinhLuongMouseClicked

    private void btnxuatfileMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnxuatfileMouseClicked
        XuLyFileExcel xuatfile = new XuLyFileExcel();
        xuatfile.xuatExcel(jTableTinhluong);
    }//GEN-LAST:event_btnxuatfileMouseClicked

    private void jLabel9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel9MouseClicked
        getLastMaLuong();
    }//GEN-LAST:event_jLabel9MouseClicked

    private void jTableTinhluongMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableTinhluongMouseClicked

        int i = jTableTinhluong.getSelectedRow();
        TableModel model = jTableTinhluong.getModel();
        String maLuong = model.getValueAt(i, 0).toString();
        txtMaLuongCN.setText(maLuong);
        txtMaCN.setText(model.getValueAt(i, 1).toString());
        txtTenCN.setText(model.getValueAt(i, 2).toString());
        txtluongcb.setText(model.getValueAt(i, 3).toString());
        txtPhuCap.setText(model.getValueAt(i, 4).toString());

        String thangLuong = model.getValueAt(i, 5).toString();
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
        txtNam.setText(model.getValueAt(i, 6).toString());

        txtLuongCN.setText(model.getValueAt(i, 9).toString());

    }//GEN-LAST:event_jTableTinhluongMouseClicked

    private void btnxuatfile1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnxuatfile1MouseClicked
        int i = jTableTinhluong.getSelectedRow();
        TableModel model = jTableTinhluong.getModel();
        String maLuong = model.getValueAt(i, 0).toString();
        String thangLuong = model.getValueAt(i, 5).toString();
        inPhieuLuongCN inphieu = new inPhieuLuongCN(lcnList(), maLuong, thangLuong);
        inphieu.setVisible(true);
        inphieu.setAlwaysOnTop(true);

    }//GEN-LAST:event_btnxuatfile1MouseClicked

    private void jLabel11MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel11MouseClicked
        conn = cn.getConnection();

        String sql = "DELETE FROM LuongCN WHERE maLuong=?";

        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, txtMaLuongCN.getText());
            MyDialog dlg = new MyDialog("Bạn có muốn xóa không", MyDialog.WARNING_DIALOG);
            if (dlg.getAction() == MyDialog.OK_OPTION) {

                pst.executeUpdate();
                new MyDialog("Xóa thành công", MyDialog.SUCCESS_DIALOG);
            }

            DefaultTableModel model = (DefaultTableModel) jTableTinhluong.getModel();
            model.setRowCount(0);
            show_BangLuong();
        } catch (SQLException ex) {
            Logger.getLogger(ChamCongNVHC.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jLabel11MouseClicked

    private void jTableTinhluongMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableTinhluongMouseReleased

        if (evt.getButton() == MouseEvent.BUTTON3) {
            // if(evt.isPopupTrigger()&& jTableTinhluong.getSelectedRow()!= 0){
            jPopupMenu1.show(evt.getComponent(), evt.getX(), evt.getY());
            //}
        }


    }//GEN-LAST:event_jTableTinhluongMouseReleased

    private void xemchitietchamcongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_xemchitietchamcongActionPerformed
        int i = jTableTinhluong.getSelectedRow();
        TableModel model = jTableTinhluong.getModel();
        String maCN = model.getValueAt(i, 1).toString();
        String thang = model.getValueAt(i, 5).toString();
        String nam = model.getValueAt(i, 6).toString();
        xemchitietchamcongCN xem = new xemchitietchamcongCN(thang, nam, maCN);
        xem.setVisible(true);
        xem.setAlwaysOnTop(true);
    }//GEN-LAST:event_xemchitietchamcongActionPerformed

    private void jMenuItemXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemXoaActionPerformed
        conn = cn.getConnection();
        int i = jTableTinhluong.getSelectedRow();
        TableModel model = jTableTinhluong.getModel();
        String maluong = model.getValueAt(i, 0).toString();
        String sql = "DELETE FROM luongCN WHERE maLuong=?";

        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, maluong);
            MyDialog dlg = new MyDialog("Bạn có muốn xóa không", MyDialog.WARNING_DIALOG);
            if (dlg.getAction() == MyDialog.OK_OPTION) {

                pst.executeUpdate();
                new MyDialog("Xóa thành công", MyDialog.SUCCESS_DIALOG);
            }

            DefaultTableModel models = (DefaultTableModel) jTableTinhluong.getModel();
            models.setRowCount(0);
            show_BangLuong();
        } catch (SQLException ex) {
            Logger.getLogger(CapNhatNVHC.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jMenuItemXoaActionPerformed
    public float luong() {
        float luong = 0;
        float luongthang = getTongLuong();
        float luongcb = Float.parseFloat(txtluongcb.getText());
        if (luongthang >= luongcb) {
            luong = luongthang;
        } else if (luongthang < luongcb && luongthang > luongcb * (70 / 100)) {
            luong = luongcb;
        } else if (luongcb > luongthang && luongthang > luongcb * (50 / 100)) {
            luong = luongcb * (50 / 100);

        } else if (luongcb > luongthang && luongthang < luongcb * (30 / 100)) {
            return luong;
        }

        return luong;
    }

    public float getThucLanh() {
        float thuclanh, luong = luong();
        float pc = Float.parseFloat(txtPhuCap.getText());
        thuclanh = luong + pc;
        return thuclanh;
    }

    public float getTongLuong() {
        String maCN = txtMaCN.getText();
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
            String sql = "select sum(luongSanPham) as Luong from ChamCongCN where maCN=?  and  ngayCham BETWEEN CAST(? AS DATE) AND CAST(? AS DATE)";
            Statement st = conn.createStatement();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, maCN);
            pst.setString(2, thangBD);
            pst.setString(3, thangKT);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                return rs.getFloat("Luong");
            }
        } catch (SQLException ex) {
            return -1;
        }
        return 0;
    }

    public int getTongSoCongHoanThanh() {
        String maCN = txtMaCN.getText();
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
            String sql = "select sum(soLuongHoanThanh) as soluong from ChamCongCN where maCN=?  and  ngayCham BETWEEN CAST(? AS DATE) AND CAST(? AS DATE) ";
            Statement st = conn.createStatement();
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, maCN);
            pst.setString(2, thangBD);
            pst.setString(3, thangKT);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                return rs.getInt("soluong");

            }
        } catch (SQLException ex) {
            return -1;
        }
        return 0;
    }

    public void getLastMaLuong() {
        try {

            conn = cn.getConnection();
            String sql = "select max(maLuong) as MALUONG from luongCN";
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            rs.next();
            rs.getString("MALUONG");
            if (rs.getString("MALUONG") == null) {
                txtMaLuongCN.setText("ML001");
            } else {
                Long mluong = Long.parseLong(rs.getString("MALUONG").substring(2, rs.getString("MALUONG").length()));
                mluong++;
                txtMaLuongCN.setText("ML" + String.format("%03d", mluong));
            }
        } catch (SQLException ex) {
            Logger.getLogger(CapNhatNVHC.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public boolean checktt() {
        ArrayList<LuongCN_DTO> list = lcnList();
        for (int i = 0; i < lcnList().size(); i++) {
            if (txtNam.getText().equals(list.get(i).getNam()) && cboThang.getSelectedItem().toString().equals(list.get(i).getThang())) {
                new MyDialog("Đã tính lương công nhân tháng " + cboThang.getSelectedItem().toString() + "rồi!!!", MyDialog.ERROR_DIALOG);
                return true;
            }
            if (txtMaLuongCN.getText().equals(list.get(i).getMaLuong())) {
                new MyDialog("Trùng mã lương", MyDialog.ERROR_DIALOG);
                return true;
            }
        }

        return false;
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel btnTinhLuong;
    private javax.swing.JLabel btnxuatfile;
    private javax.swing.JLabel btnxuatfile1;
    private javax.swing.JComboBox<String> cboThang;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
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
    private javax.swing.JTable jTableCN;
    private javax.swing.JTable jTableTinhluong;
    private javax.swing.JTextField txtLuongCN;
    private javax.swing.JTextField txtMaCN;
    private javax.swing.JTextField txtMaLuongCN;
    private javax.swing.JTextField txtNam;
    private javax.swing.JTextField txtPhuCap;
    private javax.swing.JTextField txtTenCN;
    private javax.swing.JLabel txtluongcb;
    private javax.swing.JMenuItem xemchitietchamcong;
    // End of variables declaration//GEN-END:variables
}
