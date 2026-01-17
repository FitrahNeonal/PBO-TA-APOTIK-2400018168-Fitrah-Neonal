package model;

public class Pasien {
    private String nama;
    private int umur;
    private String jenisKelamin;
    private String alamat;
    private String keluhan;
    private String tanggal;

    public Pasien(String nama, int umur, String jenisKelamin, String alamat, String keluhan, String tanggal) {
        this.nama = nama;
        this.umur = umur;
        this.jenisKelamin = jenisKelamin;
        this.alamat = alamat;
        this.keluhan = keluhan;
        this.tanggal = tanggal;
    }

    public String getNama() {
        return nama;
    }
    public int getUmur() {
        return umur;
    }
    public String getJenisKelamin() {
        return jenisKelamin;
    }
    public String getAlamat() {
        return alamat;
    }
    public String getKeluhan() {
        return keluhan;
    }
    public String getTanggal() {
        return tanggal;
    }
}