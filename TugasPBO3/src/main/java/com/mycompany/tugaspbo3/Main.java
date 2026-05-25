package com.mycompany.tugaspbo3;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== 1. MEMBUAT OBJEK DENGAN 3 CONSTRUCTOR BERBEDA ===");

        // Constructor 1
        Produk produk1 = new Produk();

        // Constructor 2 (WAJIB ada constructor 3 parameter di Produk)
        Produk produk2 = new Produk("P002", "Keyboard Mechanical", 450000);

        // Constructor 3
        Produk produk3 = new Produk("P003", "Mouse Gaming", 250000, 50, "Aksesoris");


        System.out.println("\n=== 2. MEMBUAT OBJEK DARI CLASS TURUNAN ===");

        ProdukElektronik laptop = new ProdukElektronik(
                "E001",
                "Laptop Asus",
                12000000,
                10,
                "Elektronik",
                24,
                65.0
        );


        System.out.println("\n=== 3. MENJALANKAN SEMUA METHOD ===");

        // CREATE
        laptop.createProduk();

        // READ (PASTIKAN return String di class Produk)
        String dataLaptop = laptop.readProduk();
        System.out.println("Hasil Method Read -> " + dataLaptop);

        // UPDATE
        laptop.updateStok(15);

        // DELETE (PASTIKAN return boolean)
        boolean isDeleted = laptop.deleteProduk();
        System.out.println("Apakah data terhapus? " + isDeleted);

        // METHOD TAMBAHAN (child)
        laptop.cetakSpesifikasi();

        double estimasiBiaya = laptop.hitungEstimasiBiayaListrik(5);
        System.out.println("Estimasi Biaya Listrik (5 jam/hari): Rp" + estimasiBiaya + " /hari");

        // TAMBAHAN (opsional biar lengkap)
        System.out.println("Status Garansi: " + laptop.cekGaransi());
    }
}