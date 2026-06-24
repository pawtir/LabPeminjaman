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
import com.labinv.model.Ruangan;

public class RuanganDAO {

    private Connection conn = KoneksiDB.getConnection();

    public void insert(Ruangan ruangan) {

        String sql = "INSERT INTO ruangan(nama_ruangan, lokasi) VALUES (?, ?)";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, ruangan.getNamaRuangan());
            ps.setString(2, ruangan.getLokasi());

            ps.executeUpdate();

        } catch (SQLException e) {

            System.out.println("Gagal tambah data : " + e.getMessage());

        }
    }

    public void update(Ruangan ruangan) {

        String sql = "UPDATE ruangan SET nama_ruangan=?, lokasi=? WHERE id_ruangan=?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, ruangan.getNamaRuangan());
            ps.setString(2, ruangan.getLokasi());
            ps.setInt(3, ruangan.getIdRuangan());

            ps.executeUpdate();

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }
    }

    public void hapusRuangan(int idRuangan){

        String sql = "DELETE FROM ruangan WHERE id_ruangan=?";

        try{
            Connection conn = KoneksiDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idRuangan);

            ps.executeUpdate();

        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public List<Ruangan> getAll() {

        List<Ruangan> list = new ArrayList<>();

        String sql = "SELECT * FROM ruangan";

        try {

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Ruangan r = new Ruangan();

                r.setIdRuangan(rs.getInt("id_ruangan"));
                r.setNamaRuangan(rs.getString("nama_ruangan"));
                r.setLokasi(rs.getString("lokasi"));

                list.add(r);
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }

        return list;
    }

}