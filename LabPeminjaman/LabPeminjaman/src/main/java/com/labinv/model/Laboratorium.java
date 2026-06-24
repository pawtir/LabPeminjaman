/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.labinv.model;

/**
 *
 * @author hp
 */
import java.util.ArrayList;
import java.util.List;

public class Laboratorium {

    private String namaLaboratorium;
    private List<Ruangan> daftarRuangan;

    public Laboratorium() {
        daftarRuangan = new ArrayList<>();
    }

    public Laboratorium(String namaLaboratorium) {
        this.namaLaboratorium = namaLaboratorium;
        daftarRuangan = new ArrayList<>();
    }

    public String getNamaLaboratorium() {
        return namaLaboratorium;
    }

    public void setNamaLaboratorium(String namaLaboratorium) {
        this.namaLaboratorium = namaLaboratorium;
    }

    public List<Ruangan> getDaftarRuangan() {
        return daftarRuangan;
    }

    public void tambahRuangan(Ruangan ruangan) {
        daftarRuangan.add(ruangan);
    }

    public void hapusRuangan(Ruangan ruangan) {
        daftarRuangan.remove(ruangan);
    }
}