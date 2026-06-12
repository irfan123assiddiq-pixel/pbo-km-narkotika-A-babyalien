package com.example.kms_java.model; // Perhatikan package-nya disesuaikan dengan Maven kamu

public class Putusan {
    // Enkapsulasi: Semua field bersifat private
    private String nomorPerkara;
    private String namaTerdakwa;
    private String jenisNarkotika;
    private double beratBarangBukti; // dalam gram
    private int vonisHukuman; // dalam bulan
    private double vonisDenda;

    // Static Field: Counter data untuk menghitung jumlah total putusan
    private static int jumlahData = 0;

    // Constructor 1: No-arg constructor (Tanpa parameter)
    public Putusan() {
        this.nomorPerkara = "Belum Diinput";
        this.namaTerdakwa = "Anonim";
        this.jenisNarkotika = "Belum Diketahui";
        jumlahData++;
    }

    // Constructor 2: Parameterized constructor (Dengan parameter lengkap)
    public Putusan(String nomorPerkara, String namaTerdakwa, String jenisNarkotika,
                   double beratBarangBukti, int vonisHukuman, double vonisDenda) {
        this.nomorPerkara = nomorPerkara;
        this.namaTerdakwa = namaTerdakwa;
        this.jenisNarkotika = jenisNarkotika;
        this.beratBarangBukti = beratBarangBukti;
        this.vonisHukuman = vonisHukuman;
        this.vonisDenda = vonisDenda;
        jumlahData++;
    }

    // Static Method untuk mengambil jumlah total data
    public static int getJumlahData() {
        return jumlahData;
    }

    // Method Overloading 1: Tanpa parameter
    public void tampilkanInfo() {
        System.out.println("[" + nomorPerkara + "] Terdakwa: " + namaTerdakwa + " | Vonis: " + vonisHukuman + " bulan");
    }

    // Method Overloading 2: Dengan parameter detail
    public void tampilkanInfo(boolean detail) {
        if (detail) {
            System.out.println("====== KNOWLEDGE SYSTEM PUTUSAN ======");
            System.out.println("No Perkara   : " + nomorPerkara);
            System.out.println("Terdakwa     : " + namaTerdakwa);
            System.out.println("Narkotika    : " + jenisNarkotika);
            System.out.println("Barang Bukti : " + beratBarangBukti + " gram");
            System.out.println("Vonis        : " + vonisHukuman + " bulan");
            System.out.println("Denda         : Rp " + vonisDenda);
            System.out.println("======================================");
        } else {
            tampilkanInfo();
        }
    }

    // Method Overriding: Mengubah fungsi bawaan toString() milik Java
    @Override
    public String toString() {
        return "Putusan Narkotika {" + "Nomor Perkara='" + nomorPerkara + '\'' + ", Terdakwa='" + namaTerdakwa + '\'' + '}';
    }

    // Getter dan Setter untuk Enkapsulasi Ketat
    public String getNomorPerkara() { return nomorPerkara; }
    public void setNomorPerkara(String nomorPerkara) { this.nomorPerkara = nomorPerkara; }

    public String getNamaTerdakwa() { return namaTerdakwa; }
    public void setNamaTerdakwa(String namaTerdakwa) { this.namaTerdakwa = namaTerdakwa; }

    public String getJenisNarkotika() { return jenisNarkotika; }
    public void setJenisNarkotika(String jenisNarkotika) { this.jenisNarkotika = jenisNarkotika; }

    public double getBeratBarangBukti() { return beratBarangBukti; }
    public void setBeratBarangBukti(double beratBarangBukti) { this.beratBarangBukti = beratBarangBukti; }

    public int getVonisHukuman() { return vonisHukuman; }
    public void setVonisHukuman(int vonisHukuman) { this.vonisHukuman = vonisHukuman; }

    public double getVonisDenda() { return vonisDenda; }
    public void setVonisDenda(double vonisDenda) { this.vonisDenda = vonisDenda; }
}
