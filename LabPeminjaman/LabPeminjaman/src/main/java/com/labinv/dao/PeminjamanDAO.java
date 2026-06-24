/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.labinv.dao;

/**
 *
 * @author hp
 */

import com.labinv.dao.KoneksiDB;
import com.labinv.model.Peminjaman;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PeminjamanDAO {

    public void insert(Peminjaman p){

        String sql = "INSERT INTO peminjaman(nama_mahasiswa,barang,ruangan,jumlah,tanggal_pinjam,tanggal_kembali,status) VALUES (?,?,?,?,?,?,?)";

        try(Connection conn = KoneksiDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1,p.getNamaMahasiswa());
            ps.setString(2,p.getBarang());
            ps.setString(3,p.getRuangan());
            ps.setInt(4,p.getJumlah());
            ps.setString(5,p.getTanggalPinjam());
            ps.setString(6,p.getTanggalKembali());
            ps.setString(7,p.getStatus());

            ps.executeUpdate();

            System.out.println("DATA BERHASIL DITAMBAHKAN");

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void update(Peminjaman p) {

        String sql = "UPDATE peminjaman SET "
                + "nama_mahasiswa=?, barang=?, ruangan=?, jumlah=?, "
                + "tanggal_pinjam=?, tanggal_kembali=?, status=? "
                + "WHERE id_peminjaman=?";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNamaMahasiswa());
            ps.setString(2, p.getBarang());
            ps.setString(3, p.getRuangan());
            ps.setInt(4, p.getJumlah());
            ps.setString(5, p.getTanggalPinjam());
            ps.setString(6, p.getTanggalKembali());
            ps.setString(7, p.getStatus());
            ps.setInt(8, p.getIdPeminjaman());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    public void delete(int id) {

        String sql = "DELETE FROM peminjaman WHERE id_peminjaman=?";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    public List<Peminjaman> getAll() {

        List<Peminjaman> list = new ArrayList<>();

        String sql = "SELECT * FROM peminjaman";

        try (Connection conn = KoneksiDB.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Peminjaman p = new Peminjaman();

                p.setIdPeminjaman(rs.getInt("id_peminjaman"));
                p.setNamaMahasiswa(rs.getString("nama_mahasiswa"));
                p.setBarang(rs.getString("barang"));
                p.setRuangan(rs.getString("ruangan"));
                p.setJumlah(rs.getInt("jumlah"));
                p.setTanggalPinjam(rs.getString("tanggal_pinjam"));
                p.setTanggalKembali(rs.getString("tanggal_kembali"));
                p.setStatus(rs.getString("status"));

                list.add(p);

            }

        } catch (SQLException e) {
    e.printStackTrace();

        }

        return list;

    }

}