package data;

import model.*;
import user.*;
import transaksi.*;

import java.util.ArrayList;

public class Database {
    public static ArrayList<User> users = new ArrayList<>();
    public static ArrayList<Obat> daftarObat = new ArrayList<>();
    public static ArrayList<Pembelian> dataPembelian = new ArrayList<>();

    static {
        // USER & ADMIN (DITENTUKAN DI AWAL)
        users.add(new Admin("admin", "admin123", "ADMINISTRATOR"));
        users.add(new Kasir("user", "user123", "USER"));

        // DATA OBAT
        daftarObat.add(new ObatBebas("OB01", "Paracetamol", 3000, 20, "Bebas"));
        daftarObat.add(new ObatBebas("OB02", "Vitamin C", 5000, 25, "Bebas"));
        daftarObat.add(new ObatBebas("OB03", "Antasida", 4000, 15, "Bebas"));
        daftarObat.add(new ObatBebas("OB04", "Oralit", 2000, 30, "Bebas"));
        daftarObat.add(new ObatBebas("OB05", "Minyak Kayu Putih", 10000, 10, "Bebas"));
        daftarObat.add(new ObatBebas("OB06", "Bodrex", 3500, 18, "Bebas"));
        daftarObat.add(new ObatBebas("OB07", "OBH Combi", 12000, 12, "Bebas"));

        daftarObat.add(new ObatResep("OR01", "Amoxicillin", 10000, 10, "Resep", "Dr. Andi"));
        daftarObat.add(new ObatResep("OR02", "Ciprofloxacin", 15000, 8, "Resep", "Dr. Budi"));
        daftarObat.add(new ObatResep("OR03", "Metformin", 12000, 14, "Resep", "Dr. Sari"));
        daftarObat.add(new ObatResep("OR04", "Amlodipine", 11000, 9, "Resep", "Dr. Lina"));
        daftarObat.add(new ObatResep("OR05", "Simvastatin", 13000, 11, "Resep", "Dr. Rina"));
        daftarObat.add(new ObatResep("OR06", "Omeprazole", 14000, 7, "Resep", "Dr. Andi"));
        daftarObat.add(new ObatResep("OR07", "Salbutamol", 9000, 13, "Resep", "Dr. Budi"));

        daftarObat.add(new ObatKeras("OK01", "Morphine", 50000, 5, "Keras"));
        daftarObat.add(new ObatKeras("OK02", "Diazepam", 45000, 6, "Keras"));
        daftarObat.add(new ObatKeras("OK03", "Fentanyl", 80000, 3, "Keras"));
        daftarObat.add(new ObatKeras("OK04", "Tramadol", 30000, 8, "Keras"));
        daftarObat.add(new ObatKeras("OK05", "Codeine", 40000, 4, "Keras"));
        daftarObat.add(new ObatKeras("OK06", "Ketamine", 75000, 2, "Keras"));
        daftarObat.add(new ObatKeras("OK07", "Midazolam", 60000, 5, "Keras"));
    }

    public static User cariUser(String u, String p) {
        System.out.println("INPUT USERNAME = [" + u + "]");
        System.out.println("INPUT PASSWORD = [" + p + "]");

        for (User user : users) {
            if (user.login(u, p)) {
                return user;
            }
        }
        return null;
    }

    // !! MENU UNIVERSAL !!
    public static void tampilDaftarObat() {
        System.out.println("\n=== DAFTAR OBAT APOTEK ===");

        if (Database.daftarObat.isEmpty()) {
            System.out.println("Stok obat kosong!");
            return;
        }

        System.out.println("----------------------------------------------");
        System.out.printf("%-6s %-15s %-10s %-6s %-10s\n",
                "Kode", "Nama", "Harga", "Stok", "Jenis");
        System.out.println("----------------------------------------------");

        for (Obat o : Database.daftarObat) {
            System.out.printf("%-6s %-15s Rp%-9.0f %-6d %-10s\n",
                    o.getKode(),
                    o.getNama(),
                    o.getHarga(),
                    o.getStok(),
                    o.getJenis()
            );
        }

        System.out.println("----------------------------------------------");
    }

    public static Obat cariObatByNama(String nama) {
        for (Obat o : daftarObat) {
            if (o.getNama().equalsIgnoreCase(nama)) {
                return o;
            }
        }
        return null;
    }
    // !! MENU ADMIN !!
    public static void tambahObat(Obat obat) {
        daftarObat.add(obat);
        System.out.println("Obat berhasil ditambahkan!");
    }
    public static void restokObat(String nama, int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah stok harus lebih dari 0!");
            return;
        }

        Obat obat = cariObatByNama(nama);

        if (obat == null) {
            System.out.println("Obat tidak ditemukan!");
        } else {
            obat.tambahStok(jumlah);
            System.out.println("Stok obat berhasil ditambahkan!");
        }
    }

}