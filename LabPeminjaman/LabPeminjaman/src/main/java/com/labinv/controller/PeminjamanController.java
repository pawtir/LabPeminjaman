/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.labinv.controller;

/**
 *
 * @author hp
 */

import com.labinv.dao.PeminjamanDAO;
import com.labinv.model.Peminjaman;
import java.util.List;

public class PeminjamanController {
    
    
    private PeminjamanDAO dao;
    private String ruangan;
    private String status;

    public PeminjamanController() {

        dao = new PeminjamanDAO();

    }
    
    public void updatePeminjaman(
        int id,
        String nama,
        String barang,
        String ruangan,
        int jumlah,
        String tanggalPinjam,
        String tanggalKembali,
        String status){

    Peminjaman p = new Peminjaman();

    p.setIdPeminjaman(id);
    p.setNamaMahasiswa(nama);
    p.setBarang(barang);
    p.setRuangan(ruangan);
    p.setJumlah(jumlah);
    p.setTanggalPinjam(tanggalPinjam);
    p.setTanggalKembali(tanggalKembali);
    p.setStatus(status);

    dao.update(p);
}

    public void tambahPeminjaman(
        String nama,
        String barang,
        String ruangan,
        int jumlah,
        String tanggalPinjam,
        String tanggalKembali,
        String status) {

    Peminjaman p = new Peminjaman();

    p.setNamaMahasiswa(nama);
    p.setBarang(barang);
    p.setRuangan(ruangan);
    p.setJumlah(jumlah);
    p.setTanggalPinjam(tanggalPinjam);
    p.setTanggalKembali(tanggalKembali);
    p.setStatus(status);

    dao.insert(p);
}

    public void hapusPeminjaman(int id) {

        dao.delete(id);

    }

    public List<Peminjaman> getAllPeminjaman() {

        return dao.getAll();

    }

}