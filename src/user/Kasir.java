package user;

import data.Database;
import transaksi.Transaksi;
import utils.ConsoleUtil;

public class Kasir extends User {
    private Transaksi transaksi = new Transaksi();

    public Kasir(String username, String password, String nama) {
        super(username, password, nama);
    }

    @Override
    public void tampilMenu() {
        System.out.println("==== MENU KASIR ====");
        System.out.println("1. Daftar Obat");
        System.out.println("2. Beli Obat");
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
                transaksi.beliObat();
                ConsoleUtil.pause();
                break;
            default:
                System.out.println("Menu tidak valid");
                ConsoleUtil.pause();
        }
    }
}