package com.labinv.controller;

import com.labinv.dao.PengembalianDAO;
import com.labinv.model.Pengembalian;
import java.util.List;

public class PengembalianController {

    private PengembalianDAO pengembalianDAO;

    public PengembalianController() {
        pengembalianDAO = new PengembalianDAO();
    }

    public void tambahPengembalian(
            int idPeminjaman,
            String namaPeminjam,
            String barang,
            int jumlah,
            String tanggalPinjam,
            String tanggalKembali,
            String tanggalAktual,
            String kondisiBarang,
            double denda) {

        Pengembalian p = new Pengembalian();

        p.setIdPeminjaman(idPeminjaman);
        p.setNamaPeminjam(namaPeminjam);
        p.setBarang(barang);
        p.setJumlah(jumlah);
        p.setTanggalPinjam(tanggalPinjam);
        p.setTanggalKembali(tanggalKembali);
        p.setTanggalAktual(tanggalAktual);
        p.setKondisiBarang(kondisiBarang);
        p.setDenda(denda);

        pengembalianDAO.insert(p);
    }

    public List<Pengembalian> getAllPengembalian() {
        return pengembalianDAO.getAll();
    }

    public void hapusPengembalian(int idPengembalian) {
        pengembalianDAO.delete(idPengembalian);
    }

    public void updatePengembalian(
            int idPengembalian,
            int idPeminjaman,
            String namaPeminjam,
            String barang,
            int jumlah,
            String tanggalPinjam,
            String tanggalKembali,
            String tanggalAktual,
            String kondisiBarang,
            double denda) {

        Pengembalian p = new Pengembalian();

        p.setIdPengembalian(idPengembalian);
        p.setIdPeminjaman(idPeminjaman);
        p.setNamaPeminjam(namaPeminjam);
        p.setBarang(barang);
        p.setJumlah(jumlah);
        p.setTanggalPinjam(tanggalPinjam);
        p.setTanggalKembali(tanggalKembali);
        p.setTanggalAktual(tanggalAktual);
        p.setKondisiBarang(kondisiBarang);
        p.setDenda(denda);

        pengembalianDAO.update(p);
    }
}