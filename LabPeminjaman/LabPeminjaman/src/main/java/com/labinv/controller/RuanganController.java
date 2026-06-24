/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.labinv.controller;

/**
 *
 * @author hp
 */
import com.labinv.dao.RuanganDAO;
import java.util.List;
import com.labinv.model.Ruangan;

public class RuanganController {

    private RuanganDAO ruanganDAO;

    public RuanganController() {
        ruanganDAO = new RuanganDAO();
    }

    public void tambahRuangan(String namaRuangan, String lokasi) {

        Ruangan ruangan = new Ruangan();

        ruangan.setNamaRuangan(namaRuangan);
        ruangan.setLokasi(lokasi);

        ruanganDAO.insert(ruangan);
    }
    
    public void hapusRuangan(int idRuangan) {
            ruanganDAO.hapusRuangan(idRuangan);
        }
    
    public void updateRuangan(int idRuangan, String namaRuangan, String lokasi) {

        Ruangan ruangan = new Ruangan();

        ruangan.setIdRuangan(idRuangan);
        ruangan.setNamaRuangan(namaRuangan);
        ruangan.setLokasi(lokasi);

        ruanganDAO.update(ruangan);
    }

    public List<Ruangan> getAllRuangan() {
        return ruanganDAO.getAll();
    }
}