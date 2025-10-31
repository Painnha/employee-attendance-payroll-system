/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package QuanLyLuongQuanAoPoLa;

import QuanLyLuong.GUI.CapNhatCN;
import QuanLyLuong.GUI.CapNhatHopDong;
import QuanLyLuong.GUI.CapNhatNVHC;
import QuanLyLuong.GUI.CapNhatSanPham;
import QuanLyLuong.GUI.ChamCongCN;
import QuanLyLuong.GUI.ChamCongNVHC;
import QuanLyLuong.GUI.CongDoanSanPham;
import QuanLyLuong.GUI.Home;
import QuanLyLuong.GUI.LuongCN;
import QuanLyLuong.GUI.LuongNVHC;
import QuanLyLuong.GUI.PhanCongCN;
import QuanLyLuong.GUI.ThongKeCongNhan;
import QuanLyLuong.GUI.ThongKeNVHC;
import QuanLyLuong.GUI.TimKiemHopDong;
import QuanLyLuong.GUI.TimKiemSanPham;
import QuanLyLuong.GUI.MenuItem;

import java.awt.Color;
import java.awt.Image;
import java.awt.Panel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.prefs.Preferences;
import javax.management.timer.Timer;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class Menu extends javax.swing.JFrame {

    ImageIcon icon = new ImageIcon("‪/JpnlMenuItem/IconHome.png");
    CapNhatNVHC capNhatNVHC = new CapNhatNVHC();
    ChamCongNVHC chamCongNVHC = new ChamCongNVHC();

    ConnectSQL cn = new ConnectSQL();
    Connection conn;
    ResultSet rs;

    public void clock() {
        javax.swing.Timer Time;

        //date  
        Date d = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        String date = sdf.format(d);

//time
        Time = new javax.swing.Timer(0, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Date dt = new Date();
                SimpleDateFormat st = new SimpleDateFormat("HH:mm:ss a");
                String time = st.format(dt);

                lblClock.setText("Ngày: " + date + "    Giờ: " + time);
            }
        });
        Time.start();
    }

    public Menu() {

        initComponents();
        setLocationRelativeTo(null);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        execute();
        clock();
        Image h = new ImageIcon(this.getClass().getResource("/JpnlMenuItem/FW (2).png")).getImage();
        this.setIconImage(h);

    }

    void username(String user) {
        lblUser.setText(user);
    }

    private void execute() {
        //icon
        ImageIcon iconHome = new ImageIcon(getClass().getResource("/JpnlMenuItem/IconHome.png"));
        ImageIcon iconNhanVienHanhChinh = new ImageIcon(getClass().getResource("/JpnlMenuItem/IconNVHC.png"));
        ImageIcon iconSubMenu = new ImageIcon(getClass().getResource("/JpnlMenuItem/IconDot.png"));
        ImageIcon iconCN = new ImageIcon(getClass().getResource("/JpnlMenuItem/IconCN.png"));
        ImageIcon iconSanPham = new ImageIcon(getClass().getResource("/JpnlMenuItem/IconSanPham.png"));
        ImageIcon iconHopDong = new ImageIcon(getClass().getResource("/JpnlMenuItem/IconHopDong.png"));
        ImageIcon iconThongKe = new ImageIcon(getClass().getResource("/JpnlMenuItem/IconThongKe.png"));
        //Create submenu
        MenuItem menuNVHC1 = new MenuItem(iconSubMenu, "Cập nhật", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pnlBody.removeAll();
                pnlBody.add(new CapNhatNVHC());
                pnlBody.repaint();
                pnlBody.revalidate();

            }

        });

        MenuItem menuNVHC2 = new MenuItem(iconSubMenu, "Chấm công", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                pnlBody.removeAll();
                pnlBody.add(new ChamCongNVHC());
                pnlBody.repaint();
                pnlBody.revalidate();

            }
        });
        MenuItem menuNVHC3 = new MenuItem(iconSubMenu, "Lương", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pnlBody.removeAll();
                pnlBody.add(new LuongNVHC());
                pnlBody.repaint();
                pnlBody.revalidate();
            }
        });
        //MenuItem menuNVHC4 = new MenuItem(iconSubMenu, "Tìm kiếm",null);

        MenuItem menuCN1 = new MenuItem(iconSubMenu, "Cập nhật", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pnlBody.removeAll();
                pnlBody.add(new CapNhatCN());
                pnlBody.repaint();
                pnlBody.revalidate();

            }
        });
        MenuItem menuCN2 = new MenuItem(iconSubMenu, "Phân công", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pnlBody.removeAll();
                pnlBody.add(new PhanCongCN());
                pnlBody.repaint();
                pnlBody.revalidate();
            }
        });
        MenuItem menuCN3 = new MenuItem(iconSubMenu, "Chấm công", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pnlBody.removeAll();

                pnlBody.add(new ChamCongCN());
                pnlBody.repaint();
                pnlBody.revalidate();
            }
        });
        MenuItem menuCN4 = new MenuItem(iconSubMenu, "Lương", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pnlBody.removeAll();
                pnlBody.add(new LuongCN());
                pnlBody.repaint();
                pnlBody.revalidate();
            }
        });
        MenuItem menuCN5 = new MenuItem(iconSubMenu, "Tìm kiếm", null);

        MenuItem menuSanPham1 = new MenuItem(iconSubMenu, "Cập nhật", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pnlBody.removeAll();
                pnlBody.add(new CapNhatSanPham());
                pnlBody.repaint();
                pnlBody.revalidate();
            }
        });
        MenuItem menuSanPham2 = new MenuItem(iconSubMenu, "Công đoạn", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pnlBody.removeAll();
                pnlBody.add(new CongDoanSanPham());
                pnlBody.repaint();
                pnlBody.revalidate();
            }
        });

        MenuItem menuHopDong1 = new MenuItem(iconSubMenu, "Cập nhât", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pnlBody.removeAll();
                pnlBody.add(new CapNhatHopDong());
                pnlBody.repaint();
                pnlBody.revalidate();
            }
        });

        MenuItem menuThongKe1 = new MenuItem(iconSubMenu, "Nhân viên", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pnlBody.removeAll();
                pnlBody.add(new ThongKeNVHC());
                pnlBody.repaint();
                pnlBody.revalidate();
            }
        });
        MenuItem menuThongKe2 = new MenuItem(iconSubMenu, "Công nhân", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pnlBody.removeAll();
                pnlBody.add(new ThongKeCongNhan());
                pnlBody.repaint();
                pnlBody.revalidate();
            }
        });
        MenuItem menuThongKe3 = new MenuItem(iconSubMenu, "Sản phẩm", null);
        MenuItem menuThongKe4 = new MenuItem(iconSubMenu, "Hợp đồng", null);
        //create menu
        MenuItem menuHome = new MenuItem(iconHome, "Trang chủ", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pnlBody.removeAll();
                pnlBody.add(new Home());
                pnlBody.repaint();
                pnlBody.revalidate();
            }
        });
        MenuItem menuNVHC = new MenuItem(iconNhanVienHanhChinh, "Nhân viên hành chính", null, menuNVHC1, menuNVHC2, menuNVHC3);
        MenuItem menuCN = new MenuItem(iconCN, "Công nhân", null, menuCN1, menuCN2, menuCN3, menuCN4);
        MenuItem menuSanPham = new MenuItem(iconSanPham, "Sản phẩm", null, menuSanPham1, menuSanPham2);
        MenuItem menuHopDong = new MenuItem(iconHopDong, "Hợp đồng", null, menuHopDong1);
        MenuItem menuThongKe = new MenuItem(iconThongKe, "Thống kê", null, menuThongKe1, menuThongKe2, menuThongKe3, menuThongKe4);
        addMenu(menuHome, menuNVHC, menuCN, menuSanPham, menuHopDong, menuThongKe);

    }

    private void addMenu(MenuItem... menu) {
        for (int i = 0; i < menu.length; i++) {
            menus.add(menu[i]);
            ArrayList<MenuItem> subMenu = menu[i].getSubMenu();
            for (MenuItem m : subMenu) {
                addMenu(m);
            }
        }
        menus.revalidate();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlMenu = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        menus = new javax.swing.JPanel();
        pnlBody = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lblClock = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        lblUser = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenu2 = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("FlashWork_Phần mềm chấm công");
        setIconImage(icon.getImage());

        pnlMenu.setBackground(new java.awt.Color(153, 255, 255));
        pnlMenu.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 102, 255), 2));

        jScrollPane1.setBorder(null);

        menus.setBackground(new java.awt.Color(0, 60, 179));
        menus.setLayout(new javax.swing.BoxLayout(menus, javax.swing.BoxLayout.Y_AXIS));
        jScrollPane1.setViewportView(menus);

        javax.swing.GroupLayout pnlMenuLayout = new javax.swing.GroupLayout(pnlMenu);
        pnlMenu.setLayout(pnlMenuLayout);
        pnlMenuLayout.setHorizontalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 281, Short.MAX_VALUE)
        );
        pnlMenuLayout.setVerticalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        pnlBody.setBackground(new java.awt.Color(227, 255, 255));
        pnlBody.setLayout(new java.awt.BorderLayout());

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/home (3).png"))); // NOI18N
        jLabel2.setText("jLabel2");
        pnlBody.add(jLabel2, java.awt.BorderLayout.CENTER);

        jPanel1.setBackground(new java.awt.Color(0, 0, 213));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JpnlMenuItem/FW (2).png"))); // NOI18N

        jPanel2.setBackground(new java.awt.Color(204, 255, 51));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 51, 51)));

        lblClock.setBackground(new java.awt.Color(255, 255, 255));
        lblClock.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblClock.setText("Ngày");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblClock, javax.swing.GroupLayout.DEFAULT_SIZE, 474, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblClock, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE)
        );

        jPanel3.setBackground(new java.awt.Color(0, 0, 213));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblUser.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblUser.setForeground(new java.awt.Color(255, 255, 255));
        lblUser.setText("jLabel3");

        jButton1.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 102, 102));
        jButton1.setText("Đăng xuất");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblUser, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(191, 191, 191))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblUser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(21, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 287, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 117, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jMenu1.setText("File");
        jMenuBar1.add(jMenu1);

        jMenu2.setText("Edit");
        jMenuBar1.add(jMenu2);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(pnlMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnlBody, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlBody, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        setSize(new java.awt.Dimension(1480, 711));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        DangNhap dangNhap = new DangNhap();
        dangNhap.show();
        dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblClock;
    private javax.swing.JLabel lblUser;
    private javax.swing.JPanel menus;
    private javax.swing.JPanel pnlBody;
    private javax.swing.JPanel pnlMenu;
    // End of variables declaration//GEN-END:variables
}
