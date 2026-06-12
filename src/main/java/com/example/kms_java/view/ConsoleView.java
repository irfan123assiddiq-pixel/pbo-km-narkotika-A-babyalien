package com.example.kms_java.view;

import com.example.kms_java.controller.KnowledgeController;
import com.example.kms_java.model.Putusan;
import com.example.kms_java.util.InputHandler;
import java.util.List;

public class ConsoleView {
    private KnowledgeController controller;

    public ConsoleView() {
        this.controller = new KnowledgeController();
    }

    // Menu Utama Aplikasi berbasis Teks/Konsol
    public void jalankanMenu() {
        while (true) {
            System.out.println("\n=============================================");
            System.out.println("  KMS PUTUSAN PENGADILAN NARKOTIKA (KONSOL)  ");
            System.out.println("=============================================");
            System.out.println("1. Tampilkan Semua Data Putusan (Min 50 Data)");
            System.out.println("2. Cari Data Putusan Berdasarkan No Perkara");
            System.out.println("3. Tambah Data Putusan Baru");
            System.out.println("4. Lihat Total Statistik Database");
            System.out.println("5. Keluar Aplikasi");
            System.out.println("=============================================");

            // Menggunakan InputHandler buatan Irfan yang aman dari crash (try-catch)
            int pilihan = InputHandler.readInt("Pilih menu (1-5): ");

            if (pilihan == 1) {
                tampilkanSemua();
            } else if (pilihan == 2) {
                cariData();
            } else if (pilihan == 3) {
                tambahData();
            } else if (pilihan == 4) {
                System.out.println("📊 Total data putusan saat ini: " + controller.dapatkanTotalData() + " data.");
            } else if (pilihan == 5) {
                System.out.println("Terima kasih telah menggunakan KMS Putusan Narkotika. Keluar...");
                break;
            } else {
                System.out.println("⚠️ Pilihan tidak valid! Silakan masukkan angka 1 sampai 5.");
            }
        }
    }

    private void tampilkanSemua() {
        List<Putusan> daftar = controller.dapatkanSemuaPutusan();
        System.out.println("\n--- DAFTAR SELURUH PUTUSAN NARKOTIKA ---");
        for (Putusan p : daftar) {
            p.tampilkanInfo(); // Memanggil method overloading bawaan Model
        }
    }

    private void cariData() {
        String no = InputHandler.readString("\nMasukkan Nomor Perkara yang dicari: ");
        Putusan hasil = controller.cariPutusan(no);
        if (hasil != null) {
            hasil.tampilkanInfo(true); // Memanggil method overloading detail = true
        } else {
            System.out.println("❌ Data Putusan dengan nomor perkara tersebut tidak ditemukan.");
        }
    }

    private void tambahData() {
        System.out.println("\n--- INPUT DATA PUTUSAN BARU ---");
        String no = InputHandler.readString("Nomor Perkara   : ");
        String nama = InputHandler.readString("Nama Terdakwa   : ");
        String jenis = InputHandler.readString("Jenis Narkotika : ");
        double berat = InputHandler.readDouble("Berat BB (gram) : ");
        int vonis = InputHandler.readInt("Vonis (bulan)   : ");
        double denda = InputHandler.readDouble("Vonis Denda (Rp): ");

        controller.tambahPutusanBaru(no, nama, jenis, berat, vonis, denda);
    }
}
