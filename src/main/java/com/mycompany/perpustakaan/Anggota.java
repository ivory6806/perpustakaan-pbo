/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.perpustakaan;

/**
 *
 * @author Dell
 */
public class Anggota extends User {
    private String nim;
    private String prodi;
    private String alamat;
 
    public Anggota() {
        super();
    }
 
    public Anggota(String idUser, String nama, String noTelp, String nim, String prodi, String alamat) {
        super(idUser, nama, noTelp);
        this.nim = nim;
        this.prodi = prodi;
        this.alamat = alamat;
    }
 
    public String getNim() {
        return nim;
    }
 
    public void setNim(String nim) {
        this.nim = nim;
    }
 
    public String getProdi() {
        return prodi;
    }
 
    public void setProdi(String prodi) {
        this.prodi = prodi;
    }
 
    public String getAlamat() {
        return alamat;
    }
 
    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }
 
    @Override
    public String toString() {
        return "Anggota{" + "idUser=" + idUser + ", nama=" + nama + ", noTelp=" + noTelp
                + ", nim=" + nim + ", prodi=" + prodi + ", alamat=" + alamat + '}';
    }
}
