package com.example.belajarandroid_10pplg2;

public class DataModel {
    String nama;
    String absen;
    String alamat;
    int dummy;

    public DataModel(String nama, String absen, String alamat, int dummy) {
        this.nama = nama;
        this.absen = absen;
        this.alamat = alamat;
        this.dummy = dummy;
    }

    public String getNama()
    {
        return nama;
    }

    public String getAbsen() {
        return absen;
    }

    public String getAlamat() {
        return alamat;
    }

    public int getDummy() {
        return dummy;
    }
}