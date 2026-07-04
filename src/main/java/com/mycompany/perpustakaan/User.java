package com.mycompany.perpustakaan;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Dell
 */
public class User {
    protected String idUser;
    protected String nama;
    protected String noTelp;
 
    public User() {
    }
 
    public User(String idUser, String nama, String noTelp) {
        this.idUser = idUser;
        this.nama = nama;
        this.noTelp = noTelp;
    }
 
    public String getIdUser() {
        return idUser;
    }
 
    public void setIdUser(String idUser) {
        this.idUser = idUser;
    }
 
    public String getNama() {
        return nama;
    }
 
    public void setNama(String nama) {
        this.nama = nama;
    }
 
    public String getNoTelp() {
        return noTelp;
    }
 
    public void setNoTelp(String noTelp) {
        this.noTelp = noTelp;
    }
 
    @Override
    public String toString() {
        return "User{" + "idUser=" + idUser + ", nama=" + nama + ", noTelp=" + noTelp + '}';
    }
}
