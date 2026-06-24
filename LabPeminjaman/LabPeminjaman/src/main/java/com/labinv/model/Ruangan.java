/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.labinv.model;

/**
 *
 * @author hp
 */
public class Ruangan {

    private int idRuangan;
    private String namaRuangan;
    private String lokasi;

    public Ruangan() {
    }

    public Ruangan(int idRuangan, String namaRuangan, String lokasi) {
        this.idRuangan = idRuangan;
        this.namaRuangan = namaRuangan;
        this.lokasi = lokasi;
    }

    public int getIdRuangan() {
        return idRuangan;
    }

    public void setIdRuangan(int idRuangan) {
        this.idRuangan = idRuangan;
    }

    public String getNamaRuangan() {
        return namaRuangan;
    }

    public void setNamaRuangan(String namaRuangan) {
        this.namaRuangan = namaRuangan;
    }

    public String getLokasi() {
        return lokasi;
    }

    public void setLokasi(String lokasi) {
        this.lokasi = lokasi;
    }

    @Override
    public String toString() {
        return namaRuangan;
    }
}
