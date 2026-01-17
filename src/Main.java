import java.util.Scanner;
import gui.LoginFrame;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== PILIH MODE APLIKASI ===");
        System.out.println("1. Console");
        System.out.println("2. GUI");
        System.out.print("Pilihan: ");

        int pilih = input.nextInt();

        if (pilih == 1) {
            ConsoleApp.run();
        } else {
            new LoginFrame();
        }
    }
}