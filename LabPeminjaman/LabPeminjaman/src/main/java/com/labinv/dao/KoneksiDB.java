/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.labinv.dao;

import java.sql.Connection;
import java.sql.DriverManager;
/**
 *
 * @author hp
 */
public class KoneksiDB {
    private static Connection connection;

    public static Connection getConnection() {

        Connection koneksi = null;
        try {

            String url = "jdbc:mysql://localhost:3306/inventaris_lab";
            String user = "root";
            String password = "";

            koneksi = DriverManager.getConnection(
                    url,
                    user,
                    password
            );

            System.out.println("Koneksi Berhasil!");

        } catch (Exception e) {

            System.out.println("Koneksi Gagal!");
            System.out.println(e.getMessage());

        }

        return koneksi;
    }
}
