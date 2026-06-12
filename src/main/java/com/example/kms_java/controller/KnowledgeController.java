package com.example.kms_java.controller;

import com.example.kms_java.model.KnowledgeRepository;
import com.example.kms_java.model.Putusan;
import java.util.List;

public class KnowledgeController {
    // Controller memegang referensi ke Model (Repository)
    private KnowledgeRepository repository;

    // Constructor untuk menginisialisasi repositori
    public KnowledgeController() {
        this.repository = new KnowledgeRepository();
    }

    // Mengambil semua data untuk diberikan ke View
    public List<Putusan> dapatkanSemuaPutusan() {
        return repository.getAllPutusan();
    }

    // Menangani logika penambahan data putusan baru
    public void tambahPutusanBaru(String no, String nama, String jenis, double berat, int vonis, double denda) {
        Putusan putusanBaru = new Putusan(no, nama, jenis, berat, vonis, denda);
        repository.tambahPutusan(putusanBaru);
        System.out.println("✅ Sukses: Putusan perkara " + no + " berhasil disimpan ke sistem!");
    }

    // Menangani logika pencarian data berdasarkan nomor perkara
    public Putusan cariPutusan(String nomorPerkara) {
        return repository.cariBerdasarkanNomor(nomorPerkara);
    }

    // Mendapatkan total statistik jumlah data saat ini (Static Method Call)
    public int dapatkanTotalData() {
        return Putusan.getJumlahData();
    }
}
