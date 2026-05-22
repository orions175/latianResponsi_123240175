/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihanresponsi.model;

import java.sql.*;

/**
 *
 * @author Orions29
 */
public class ConnectorDB {

    public static Connection connection;

    public static Connection getConnection() {
        if (connection == null) {
            try {
//                Identitas Database
                String url = "jdbc:mariadb://localhost:3306/recruit_db";
                String user = "root";     
                String password = "";     

//                Nama package driver MariaDB bisa mbaca di reference nanti
                Class.forName("org.mariadb.jdbc.Driver");

//                bikin Koneksi
                connection = DriverManager.getConnection(url, user, password);
                System.out.println("Koneksi ke MariaDB Berhasil!");

            } catch (ClassNotFoundException e) {
                System.out.println("Driver MariaDB Tidak Ditemukan! : " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("Koneksi Gagal! Kesalahan SQL : " + e.getMessage());
            }
        } else {
        }
        return connection;

    }

}
