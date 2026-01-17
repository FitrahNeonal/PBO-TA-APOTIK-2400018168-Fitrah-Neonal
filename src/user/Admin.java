package user;

import data.Database;
import model.*;
import transaksi.Pembelian;
import utils.ConsoleUtil;

import java.util.Scanner;

public class Admin extends User {
    static Scanner input = new Scanner(System.in);

    Obat obat;

    public Admin(String username, String password, String nama) {
        super(username, password, nama);
    }
    @Override
    public void tampilMenu() {
        System.out.println("==== MENU ADMIN ====");
        System.out.println("1. Daftar Obat");
        System.out.println("2. Tambah Obat");
        System.out.println("3. Restok Obat");
        System.out.println("4. Data Pembelian");
        System.out.println("5. Hapus Obat");
        System.out.println("0. KELUAR");
    }
    @Override
    public void handleMenu(int menu) {
        switch (menu) {
            case 1:
                Database.tampilDaftarObat();
                ConsoleUtil.pause();
                break;
            case 2:
                tambahObat();
                ConsoleUtil.pause();
                break;
            case 3:
                restokObat();
                ConsoleUtil.pause();
                break;
            case 4:
                tampilDataPembelian();
                ConsoleUtil.pause();
                break;
            case 5:
                hapusObat();
                ConsoleUtil.pause();
                break;
            default:
                System.out.println("Menu tidak valid");
                ConsoleUtil.pause();
        }
    }

    // !!  FITUR !!
    private void tambahObat() {
        System.out.println("\n=== TAMBAH OBAT ===");
        System.out.println("1. Obat Bebas");
        System.out.println("2. Obat Resep");
        System.out.println("3. Obat Keras");
        System.out.print("Pilih jenis obat: ");
        int jenis = input.nextInt();
        input.nextLine();

        System.out.print("Kode Obat: ");
        String kode = input.nextLine();
        System.out.print("Nama Obat: ");
        String nama = input.nextLine();
        System.out.print("Harga: ");
        double harga = input.nextDouble();
        System.out.print("Stok: ");
        int stok = input.nextInt();
        input.nextLine();

        switch (jenis) {
            case 1:
                obat = new ObatBebas(kode, nama, harga, stok, "Bebas");
                break;
            case 2:
                System.out.print("Nama Dokter: ");
                String dokter = input.nextLine();
                obat = new ObatResep(kode, nama, harga, stok, "Resep", dokter);
                break;
            case 3:
                obat = new ObatKeras(kode, nama, harga, stok, "Keras");
                break;
            default:
                System.out.println("Jenis obat tidak valid");
                return;
        }
        Database.tambahObat(obat);
    }
    private void restokObat() {
        System.out.println("\n=== RESTOK OBAT ===");
        Database.tampilDaftarObat();
        System.out.print("\nMasukkan nama obat: ");
        String nama = input.nextLine().trim();
        System.out.print("Jumlah stok tambahan: ");
        String inputJumlah = input.nextLine().trim();

        int jumlah;
        try {
            // Variabel inputJumlah itu String dulu biar aman gaada masalah dgn inputanner, LALU DI PARSE KE INT
            jumlah = Integer.parseInt(inputJumlah);
        } catch (NumberFormatException e) {
            System.out.println("Jumlah stok harus berupa angka!");
            return;
        }
        Database.restokObat(nama, jumlah);
    }
    public void tampilDataPembelian() {
        System.out.println("\n=== DATA PEMBELIAN OBAT ===");
        if (Database.dataPembelian.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }

        int no = 1;
        for (Pembelian p : Database.dataPembelian) {
            System.out.println("\nTransaksi #" + no++);
            System.out.println("Tanggal      : " + p.getTanggal());
            System.out.println("Nama Pasien  : " + p.getPasien().getNama());
            System.out.println("Umur         : " + p.getPasien().getUmur());
            System.out.println("Jenis Kelamin: " + p.getPasien().getJenisKelamin());
            System.out.println("Alamat       : " + p.getPasien().getAlamat());
            System.out.println("Keluhan      : " + p.getPasien().getKeluhan());

            System.out.println("Obat         : " + p.getObat().getNama());
            System.out.println("Jumlah       : " + p.getJumlah());
            System.out.println("Total Bayar  : Rp" + p.getTotal());
        }
    }
    public void hapusObat() {
        System.out.println("\n=== HAPUS OBAT ===");
        if (Database.daftarObat.isEmpty()) {
            System.out.println("Stok obat kosong!");
            return;
        }
        // tampilkan daftar obat dulu
        System.out.println("\nDaftar Obat:");
        for (Obat o : Database.daftarObat) {
            System.out.println("- " + o.getNama());
        }

        System.out.print("\nMasukkan nama obat yang akan dihapus: ");
        String nama = input.nextLine();

        boolean ditemukan = false;
        for (int i = 0; i < Database.daftarObat.size(); i++) {
            Obat o = Database.daftarObat.get(i);

            if (o.getNama().equalsIgnoreCase(nama)) {
                Database.daftarObat.remove(i);
                ditemukan = true;
                System.out.println("Obat berhasil dihapus!");
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("Obat tidak ditemukan!");
        }
    }

}