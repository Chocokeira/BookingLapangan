package com.example.bookinglapangan;

public class Lapangan {

    private String nama;
    private String harga;

    public Lapangan() {
    }

    public Lapangan(String nama, String harga) {
        this.nama = nama;
        this.harga = harga;
    }

    public String getNama() {
        return nama;
    }

    public String getHarga() {
        return harga;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setHarga(String harga) {
        this.harga = harga;
    }
}
