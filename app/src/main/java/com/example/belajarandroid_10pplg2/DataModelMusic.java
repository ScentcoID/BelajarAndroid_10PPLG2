package com.example.belajarandroid_10pplg2;

public class DataModelMusic {
    String namaLagu;
    String namaAlbum;
    String namaBand;
    String Durasi;
    String Key;
    int gambar;

    public DataModelMusic(String namaLagu, String namaAlbum, String namaBand, String Durasi,String Key, int gambar) {
        this.namaLagu  = namaLagu;
        this.namaAlbum = namaAlbum;
        this.namaBand  = namaBand;
        this.Durasi    = Durasi;
        this.Key       = Key;
        this.gambar    = gambar;
    }

    public String getNamaLagu() {
        return namaLagu;
    }

    public String getNamaAlbum() {
        return  namaAlbum;
    }
    public String getNamaBand() {
        return namaBand;
    }

    public String getDurasi() {
        return Durasi;
    }

    public String getKey(){
        return Key;
    }
    public int getGambar() {
        return gambar;
    }
}
