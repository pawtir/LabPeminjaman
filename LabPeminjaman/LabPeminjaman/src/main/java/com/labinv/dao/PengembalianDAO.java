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
import com.labinv.model.Pengembalian;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PengembalianDAO {

    public void insert(Pengembalian p){

        String sql = "INSERT INTO pengembalian "
                + "(id_peminjaman,nama_peminjam,barang,jumlah,"
                + "tanggal_pinjam,tanggal_kembali,tanggal_aktual,"
                + "kondisi_barang,denda)"
                + " VALUES (?,?,?,?,?,?,?,?,?)";

        try(Connection conn = KoneksiDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,p.getIdPeminjaman());
            ps.setString(2,p.getNamaPeminjam());
            ps.setString(3,p.getBarang());
            ps.setInt(4,p.getJumlah());
            ps.setString(5,p.getTanggalPinjam());
            ps.setString(6,p.getTanggalKembali());
            ps.setString(7,p.getTanggalAktual());
            ps.setString(8,p.getKondisiBarang());
            ps.setDouble(9,p.getDenda());

            ps.executeUpdate();

        }catch(SQLException e){
        e.printStackTrace();
    }

    }

    public void update(Pengembalian p){

        String sql = "UPDATE pengembalian SET "
                + "id_peminjaman=?,"
                + "nama_peminjam=?,"
                + "barang=?,"
                + "jumlah=?,"
                + "tanggal_pinjam=?,"
                + "tanggal_kembali=?,"
                + "tanggal_aktual=?,"
                + "kondisi_barang=?,"
                + "denda=? "
                + "WHERE id_pengembalian=?";

        try(Connection conn = KoneksiDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,p.getIdPeminjaman());
            ps.setString(2,p.getNamaPeminjam());
            ps.setString(3,p.getBarang());
            ps.setInt(4,p.getJumlah());
            ps.setString(5,p.getTanggalPinjam());
            ps.setString(6,p.getTanggalKembali());
            ps.setString(7,p.getTanggalAktual());
            ps.setString(8,p.getKondisiBarang());
            ps.setDouble(9,p.getDenda());
            ps.setInt(10,p.getIdPengembalian());

            ps.executeUpdate();

        }catch(SQLException e){
        e.printStackTrace();
    }

    }

    public void delete(int id){

        String sql = "DELETE FROM pengembalian WHERE id_pengembalian=?";

        try(Connection conn = KoneksiDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,id);

            ps.executeUpdate();

        }catch(SQLException e){
        e.printStackTrace();
    }

    }

    public List<Pengembalian> getAll(){

        List<Pengembalian> list = new ArrayList<>();

        String sql = "SELECT * FROM pengembalian";

        try(Connection conn = KoneksiDB.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql)){

            while(rs.next()){

                Pengembalian p = new Pengembalian();

                p.setIdPengembalian(rs.getInt("id_pengembalian"));
                p.setIdPeminjaman(rs.getInt("id_peminjaman"));
                p.setNamaPeminjam(rs.getString("nama_peminjam"));
                p.setBarang(rs.getString("barang"));
                p.setJumlah(rs.getInt("jumlah"));
                p.setTanggalPinjam(rs.getString("tanggal_pinjam"));
                p.setTanggalKembali(rs.getString("tanggal_kembali"));
                p.setTanggalAktual(rs.getString("tanggal_aktual"));
                p.setKondisiBarang(rs.getString("kondisi_barang"));
                p.setDenda(rs.getDouble("denda"));

                list.add(p);

            }

        }catch(SQLException e){
        e.printStackTrace();
    }

        return list;

    }

}
