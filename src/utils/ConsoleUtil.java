package utils;

import java.util.Scanner;

public class ConsoleUtil {

    public static void pause() {
        System.out.println("\nTekan ENTER untuk melanjutkan...");
        Scanner sc = new Scanner(System.in);
        sc.nextLine();
    }
}