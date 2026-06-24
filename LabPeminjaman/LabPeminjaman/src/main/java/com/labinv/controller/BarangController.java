/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.labinv.controller;

/**
 *
 * @author hp
 */
import com.labinv.dao.BarangDAO;
import com.labinv.model.Barang;
import java.util.List;

public class BarangController {

    private BarangDAO barangDAO;

    public BarangController() {
        barangDAO = new BarangDAO();
    }

    public void tambahBarang(String namaBarang, String kategori, int stok, String kondisi) {

        Barang barang = new Barang();

        barang.setNamaBarang(namaBarang);
        barang.setKategori(kategori);
        barang.setStok(stok);
        barang.setKondisi(kondisi);

        barangDAO.insert(barang);
    }
    
    public void hapusBarang(int idBarang){
        barangDAO.hapusBarang(idBarang);
    }
    
    public void updateBarang(int idBarang, String namaBarang, String kategori, int stok, String kondisi) {
        
        Barang barang = new Barang();

        barang.setIdBarang(idBarang);
        barang.setNamaBarang(namaBarang);
        barang.setKategori(kategori);
        barang.setStok(stok);
        barang.setKondisi(kondisi);

        barangDAO.update(barang);
    }

    public List<Barang> getAllBarang() {
        return barangDAO.getAll();
    }
}