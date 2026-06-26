package model;

public class Produk {
    protected String nama;
    protected int harga;
    protected int qty;

    public Produk() {
    }

    public Produk(String nama, int harga, int qty) {
        this.nama = nama;
        this.harga = harga;
        this.qty = qty;
    }

    public String getNama() {
        return nama;
    }

    public int getHarga() {
        return harga;
    }

    public int getQty() {
        return qty;
    }
}
