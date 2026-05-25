package com.mycompany.tugaspbo3;

public class Produk {
    String idProduk;
    String namaProduk;
    double harga;
    int stok;
    String kategori;

    // Constructor 1
    public Produk() {
        this.idProduk = "UNKNOWN";
        this.namaProduk = "Produk Baru";
        this.harga = 0.0;
        this.stok = 0;
        this.kategori = "Umum";
        System.out.println("[Constructor 1] Objek Produk kosong berhasil dibuat.");
    }

    // Constructor 2
    public Produk(String idProduk, String namaProduk, double harga) {
        this.idProduk = idProduk;
        this.namaProduk = namaProduk;
        this.harga = harga;
        this.stok = 0;
        this.kategori = "Umum";
        System.out.println("[Constructor 2] Objek Produk (" + namaProduk + ") berhasil dibuat.");
    }

    // Constructor 3
    public Produk(String idProduk, String namaProduk, double harga, int stok, String kategori) {
        this.idProduk = idProduk;
        this.namaProduk = namaProduk;
        this.harga = harga;
        this.stok = stok;
        this.kategori = kategori;
        System.out.println("[Constructor 3] Objek Produk lengkap (" + namaProduk + ") berhasil dibuat.");
    }

    // CREATE
    public void createProduk() {
        String sql = "INSERT INTO tabel_produk (id_produk, nama, harga, stok, kategori) VALUES ('" 
                + idProduk + "', '" + namaProduk + "', " + harga + ", " + stok + ", '" + kategori + "');";
        System.out.println("\n[SQL Executed] " + sql);
    }

    // READ (DIPERBAIKI → return String)
    public String readProduk() {
        String sql = "SELECT * FROM tabel_produk;";
        return "[SQL Executed] " + sql;
    }

    // UPDATE (tambahan method sesuai Main)
    public void updateStok(int stokBaru) {
        this.stok = stokBaru;
        String sql = "UPDATE tabel_produk SET stok = " + stokBaru + " WHERE id_produk = '" + idProduk + "';";
        System.out.println("[SQL Executed] " + sql);
    }

    // UPDATE PRODUK (opsional, tetap dipakai kalau mau)
    public String updateProduk(int stokBaru) {
        String sql = "UPDATE tabel_produk SET nama='" + namaProduk + "', harga=" + harga 
                + " WHERE id_produk='" + idProduk + "';";
        return "[SQL Executed] " + sql;
    }

    // DELETE (DIPERBAIKI → boolean)
    public boolean deleteProduk() {
        String sql = "DELETE FROM tabel_produk WHERE id_produk = '" + idProduk + "';";
        System.out.println("[SQL Executed] " + sql);
        return true; // simulasi berhasil
    }
}