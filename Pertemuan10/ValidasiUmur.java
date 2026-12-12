package Pertemuan10;

import java.util.Scanner;

public class ValidasiUmur {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Validasi Umur");
        System.out.println("Masukkan Umur Kalian (Harus Angka): ");

        String inputUser = scanner.nextLine();

        try {
            int usia = Integer.parseInt(inputUser);

            System.out.println("Usia kamu sekarang adalah: " + usia + "Tahun");
            System.out.println("Usia kamu 5 Tahun kedepan adalah: " + (usia + 5) + "Tahun");
        } catch (NumberFormatException e) {
            System.out.println("Angka tidak valid");
            System.out.println("Error system: " + e.getMessage());
        } finally {
            System.out.println("Program selesai");
            scanner.close();
        }
    }
}
