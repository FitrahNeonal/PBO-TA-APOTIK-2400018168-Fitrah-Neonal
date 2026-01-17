package transaksi;

import data.Database;
import model.Obat;
import model.ObatKeras;
import model.Pasien;
import utils.FileUtils;

import java.util.Scanner;

public class Transaksi {

    public void beliObat() {
        Scanner input = new Scanner(System.in);

        System.out.println("\n=== DATA PEMBELI ===");
        System.out.print("Nama            : ");
        String nama = input.nextLine();
        System.out.print("Umur            : ");
        String inputUmur =input.nextLine();
        int umur;
        try {
            umur = Integer.parseInt(inputUmur);
        } catch (NumberFormatException e) {
            System.out.println("Umur harus berupa angka!");
            return;
        }
        System.out.print("Jenis Kelamin   : ");
        String jk = input.nextLine();
        System.out.print("Alamat          : ");
        String alamat = input.nextLine();
        System.out.print("Keluhan         : ");
        String keluhan = input.nextLine();

        String tanggal = java.time.LocalDate.now().toString();

        System.out.println("\n=== PEMBELIAN OBAT ===");
        Database.tampilDaftarObat();
        System.out.print("\nMasukkan nama obat: ");
        String namaObat = input.nextLine().trim();

        // CARI OBAT, ADA ATAU TIDAK
        Obat obat = Database.cariObatByNama(namaObat);
        if (obat == null) {
            System.out.println("Obat tidak ditemukan!");
            return;
        }
        // VALIDASI Jumlah beli, jumlah stok,
        System.out.print("Jumlah beli: ");
        String inputJumlah = input.nextLine();
        int jumlah;
        try {
            jumlah = Integer.parseInt(inputJumlah);
        } catch (NumberFormatException e) {
            System.out.println("Jumlah harus berupa angka!");
            return;
        }
        if (jumlah <= 0) {
            System.out.println("Jumlah harus lebih dari 0!");
            return;
        }
        if (obat.getStok() < jumlah) {
            System.out.println("Stok tidak mencukupi!");
            return;
        }

        // VALIDASI JIKA OBAT KERAS
        if (obat instanceof ObatKeras) {
            if (umur < 18) {
                System.out.println("❌ Obat keras hanya boleh untuk usia 18+");
                return;
            }
            System.out.print("Apakah memiliki resep dokter? (ya/tidak): ");
            String resep = input.nextLine();
            if (!resep.equalsIgnoreCase("ya")) {
                System.out.println("❌ Pembelian obat keras harus dengan resep dokter!");
                return;
            }
        }

        // HITUNG TOTAL & UPDATE STOK
        double total = obat.getHarga() * jumlah;
        obat.kurangiStok(jumlah);

        System.out.println("\n=== RINGKASAN PEMBELIAN ===");
        System.out.println("Nama Obat   : " + obat.getNama());
        System.out.println("Harga       : Rp" + obat.getHarga());
        System.out.println("Jumlah      : " + jumlah);
        System.out.println("Total Bayar : Rp" + total);
        System.out.println("Sisa Stok   : " + obat.getStok());

        System.out.println("\n✅ Transaksi berhasil!");
        // SIMPAN DATA PASIEN DAN PEMBELIAN
        Pasien pasien = new Pasien(nama, umur, jk, alamat, keluhan, tanggal);
        Pembelian pembelian = new Pembelian(pasien, obat, jumlah, total, tanggal);
        Database.dataPembelian.add(pembelian);
        FileUtils.saveToFile();
    }
}