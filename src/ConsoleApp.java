import data.Database;
import transaksi.Transaksi;
import user.User;

import java.util.Scanner;

public class ConsoleApp {
    public static void run() {
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== LOGIN APOTEK ===");
            System.out.print("Username: ");
            String u = input.nextLine().trim();
            System.out.print("Password: ");
            String p = input.nextLine().trim();

            User user = Database.cariUser(u, p);
            // kalau login salah
            if (user == null) {
                System.out.println("Login gagal!");
                continue;
            }
            //Login berhasil
            System.out.println("Login berhasil! Selamat datang " + user.getNama() + "!!");
            // TAMPILKAN MENU, sesuai user
            while (true) {
                user.tampilMenu();
                System.out.print("Pilih menu: ");
                int menu = input.nextInt();
                input.nextLine();

                if (menu == 0) {
                    System.out.println("Keluar dari menu "+ user.getNama() );
                    break;
                }
                // PANGGIL MENU YG DIPILIH, SESUAI USER YG DIPIIH
                user.handleMenu(menu);
            }
        }
    }
}
