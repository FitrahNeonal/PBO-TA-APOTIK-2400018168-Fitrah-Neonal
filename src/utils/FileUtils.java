package utils;

import data.Database;
import transaksi.Pembelian;
import model.Pasien;

import java.io.FileWriter;
import java.io.IOException;

public class FileUtils {
    public static void saveToFile() {
        if (Database.dataPembelian.isEmpty()) {
            System.out.println("Belum ada transaksi untuk disimpan.");
            return;
        }

        String namaFile = "data_pembelian.txt";
        try (FileWriter fw = new FileWriter(namaFile)) {
            fw.write("===== DATA PEMBELIAN APOTIK =====");

            int no = 1;
            for (Pembelian p : Database.dataPembelian) {
                Pasien ps = p.getPasien();

                fw.write("Transaksi #" + no++ + "\n");
                fw.write("Tanggal        : " + p.getTanggal() + "\n");
                fw.write("Nama Pasien    : " + ps.getNama() + "\n");
                fw.write("Umur           : " + ps.getUmur() + "\n");
                fw.write("Jenis Kelamin  : " + ps.getJenisKelamin() + "\n");
                fw.write("Alamat         : " + ps.getAlamat() + "\n");
                fw.write("Keluhan        : " + ps.getKeluhan() + "\n");
                fw.write("Obat           : " + p.getObat().getNama() + "\n");
                fw.write("Jumlah         : " + p.getJumlah() + "\n");
                fw.write("Total Bayar    : Rp" + p.getTotal() + "\n");
                fw.write("--------------------------------\n\n");
            }
            System.out.println("Data pembelian berhasil disimpan ke file "+ namaFile);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan data pembelian.");
        }
    }
}
