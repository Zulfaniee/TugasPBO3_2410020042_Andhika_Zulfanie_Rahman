package com.mycompany.tugaspbo3;

public class ProdukElektronik extends Produk {
    private final int garansiBulan;
    private final double dayaWatt;

    public ProdukElektronik(String idProduk, String namaProduk, double harga, int stok, String kategori, int garansiBulan, double dayaWatt) {
        super(idProduk, namaProduk, harga, stok, kategori);
        this.garansiBulan = garansiBulan;
        this.dayaWatt = dayaWatt;
        System.out.println("[Child Constructor] Objek Produk Elektronik (" + namaProduk + ") berhasil dibuat.");
    }

    // GANTI NAMA METHOD → supaya sesuai Main
    public void cetakSpesifikasi() {
        System.out.println("ID Produk: " + idProduk);
        System.out.println("Nama: " + namaProduk);
        System.out.println("Harga: " + harga);
        System.out.println("Stok: " + stok);
        System.out.println("Kategori: " + kategori);
        System.out.println("Garansi: " + garansiBulan + " bulan");
        System.out.println("Daya Watt: " + dayaWatt);
    }

    public double hitungEstimasiBiayaListrik(int jamPerHari) {
        double tarifPerKwh = 1500;
        return (dayaWatt * jamPerHari * tarifPerKwh) / 1000;
    }

    public String cekGaransi() {
        if (garansiBulan >= 12) {
            return "Garansi panjang";
        } else {
            return "Garansi pendek";
        }
    }
}