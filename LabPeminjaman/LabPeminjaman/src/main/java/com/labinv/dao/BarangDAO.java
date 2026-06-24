/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.labinv.dao;

/**
 *
 * @author hp
 */
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.labinv.dao.KoneksiDB;
import com.labinv.model.Barang;

public class BarangDAO {

    private Connection conn = KoneksiDB.getConnection();

    public void insert(Barang barang) {
        String sql = "INSERT INTO barang(nama_barang, kategori, stok, kondisi) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, barang.getNamaBarang());
            ps.setString(2, barang.getKategori());
            ps.setInt(3, barang.getStok());
            ps.setString(4, barang.getKondisi());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Gagal tambah data: " + e.getMessage());
        }
    }

    public void update(Barang barang) {
        String sql = "UPDATE barang SET nama_barang=?, kategori=?, stok=?, kondisi=? WHERE id_barang=?";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, barang.getNamaBarang());
            ps.setString(2, barang.getKategori());
            ps.setInt(3, barang.getStok());
            ps.setString(4, barang.getKondisi());
            ps.setInt(5, barang.getIdBarang());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Gagal update data: " + e.getMessage());
        }
    }

    public void hapusBarang(int idBarang){

        String sql = "DELETE FROM barang WHERE id_barang=?";

        try{
            Connection conn = KoneksiDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idBarang);

            ps.executeUpdate();

        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public List<Barang> getAll() {

        List<Barang> listBarang = new ArrayList<>();

        String sql = "SELECT * FROM barang";

        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Barang barang = new Barang();

                barang.setIdBarang(rs.getInt("id_barang"));
                barang.setNamaBarang(rs.getString("nama_barang"));
                barang.setKategori(rs.getString("kategori"));
                barang.setStok(rs.getInt("stok"));
                barang.setKondisi(rs.getString("kondisi"));

                listBarang.add(barang);
            }

        } catch (SQLException e) {
            System.out.println("Gagal tampil data: " + e.getMessage());
        }

        return listBarang;
    }
}
