package model;

public abstract class Obat {
    protected String kode;
    protected String nama;
    protected double harga;
    protected int stok;
    protected String jenis;

    public Obat(String kode, String nama, double harga, int stok, String jenis) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
        this.jenis = jenis;
    }

    // ENKAPSULASI
    public String getKode() {
        return kode;
    }
    public String getNama() {
        return nama;
    }
    public double getHarga() {
        return harga;
    }
    public int getStok() {
        return stok;
    }
    public String getJenis() {
        return jenis;
    }
    public void setStok(int stok) {
        this.stok = stok;
    }

    // POLIMORFISME
    public void tambahStok(int jumlah) {
        if (jumlah > 0) {
            stok += jumlah;
        }
    }
    public void kurangiStok(int jumlah) {
        this.stok -= jumlah;
    }
}