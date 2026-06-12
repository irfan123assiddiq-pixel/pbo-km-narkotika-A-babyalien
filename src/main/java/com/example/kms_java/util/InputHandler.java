package com.example.kms_java.util;

import java.util.Scanner;

public class InputHandler {
    private static final Scanner scanner = new Scanner(System.in);

    // Membaca input teks biasa dari user
    public static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    // Membaca input angka bulat (Integer) dengan proteksi Try-Catch wajib tugas besar
    public static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String input = scanner.nextLine();
                return Integer.parseInt(input); // Konversi teks ke angka bulat
            } catch (NumberFormatException e) {
                // Program menangkap error angka ilegal di sini dan tidak akan crash
                System.out.println("⚠️ ERROR: Input harus berupa angka bulat! Silakan coba lagi.");
            }
        }
    }

    // Membaca input angka pecahan/desimal (Double) dengan proteksi Try-Catch
    public static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String input = scanner.nextLine();
                return Double.parseDouble(input); // Konversi teks ke angka desimal
            } catch (NumberFormatException e) {
                System.out.println("⚠️ ERROR: Input harus berupa angka desimal (gunakan titik sebagai koma)! Silakan coba lagi.");
            }
        }
    }
}
