package com.example.kms_java.model;

import java.util.ArrayList;
import java.util.List;

public class KnowledgeRepository {
    // Koleksi data utama menggunakan ArrayList sesuai aturan tugas
    private List<Putusan> daftarPutusan;

    // Constructor: Otomatis mengisi 50 data sampel saat objek dibuat
    public KnowledgeRepository() {
        this.daftarPutusan = new ArrayList<>();
        generateSampleData();
    }

    // Mengisi minimal 50 data sampel awal menggunakan variasi acak (looping)
    private void generateSampleData() {
        String[] namaTerdakwaSample = {
                "Budi Santoso", "Andi Wijaya", "Siti Rahma", "Rian Hidayat", "Eko Prasetyo",
                "Dewi Lestari", "Ferry Irawan", "Agus Salim", "Diana Putri", "Hendra Wijaya"
        };

        String[] jenisNarkotikaSample = {"Sabu", "Ganja", "Ekstasi", "Tembakau Sintetis"};

        for (int i = 1; i <= 52; i++) { // Membuat 52 data sampel (memenuhi syarat min 50)
            String noPerkara = i + "/Pid.Sus/2026/PN.Mlg";
            String terdakwa = namaTerdakwaSample[i % namaTerdakwaSample.length] + " " + (10 + i);
            String jenis = jenisNarkotikaSample[i % jenisNarkotikaSample.length];

            // Variasi berat barang bukti dan vonis agar data terlihat riil
            double berat = Math.round((0.5 + (i * 0.25)) * 100.0) / 100.0;
            int vonisBulan = 48 + (i * 2); // Minimal 4 tahun (48 bulan) ke atas
            double denda = 800000000.0 + (i * 10000000.0); // Minimal 800 juta

            Putusan p = new Putusan(noPerkara, terdakwa, jenis, berat, vonisBulan, denda);
            daftarPutusan.add(p);
        }
    }

    // Fitur CRUD 1: Create (Tambah Data)
    public void tambahPutusan(Putusan putusan) {
        daftarPutusan.add(putusan);
    }

    // Fitur CRUD 2: Read All (Ambil semua data)
    public List<Putusan> getAllPutusan() {
        return daftarPutusan;
    }

    // Fitur CRUD 3: Cari Berdasarkan Nomor Perkara
    public Putusan cariBerdasarkanNomor(String nomorPerkara) {
        for (Putusan p : daftarPutusan) {
            if (p.getNomorPerkara().equalsIgnoreCase(nomorPerkara)) {
                return p;
            }
        }
        return null; // Jika tidak ditemukan
    }
}
