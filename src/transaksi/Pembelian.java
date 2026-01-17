package transaksi;

import model.Obat;
import model.Pasien;

public class Pembelian {
    private Pasien pasien;
    private Obat obat;
    private int jumlah;
    private double total;
    private String tanggal;

    public Pembelian(Pasien pasien, Obat obat, int jumlah, double total, String tanggal) {
        this.pasien = pasien;
        this.obat = obat;
        this.jumlah = jumlah;
        this.total = total;
        this.tanggal = tanggal;
    }
    public Pasien getPasien() {
        return pasien;
    }
    public Obat getObat() {
        return obat;
    }
    public int getJumlah() {
        return jumlah;
    }
    public double getTotal() {
        return total;
    }
    public String getTanggal() {
        return tanggal;
    }
}