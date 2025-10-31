/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package QuanLyLuongQuanAoPoLa;

import com.microsoft.sqlserver.jdbc.SQLServerDataSource;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ntant
 */
public class ConnectSQL {

    private static String servername = "LAPTOP-CKKTF2EA\\SQLEXPRESS";
    private static String username = "sa";
    private static String dbname = "QLLuongSanPhamQuanAoPoLa";
    private static Integer portnumber = 1433;
    private static String password = "123";

    public static Connection getConnection() {
        Connection cnx = null;
        SQLServerDataSource datasource = new SQLServerDataSource();
        datasource.setServerName(servername);
        datasource.setUser(username);
        datasource.setPassword(password);
        datasource.setDatabaseName(dbname);
        datasource.setPortNumber(portnumber);

        try {
            cnx = datasource.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger("Get Connection -> " + ConnectSQL.class.getName()).log(Level.SEVERE, null, ex);
        }

        return cnx;
    }

}
