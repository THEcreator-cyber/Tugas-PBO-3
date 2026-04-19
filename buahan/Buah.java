/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package buahan;

/**
 *
 * @author PCm
 */
public class Buah {
    private final String nama;
    private final double harga;
    private int stok;

    // Konstruktor sesuai gambar (n:nama, h:harga, s:stok)
    public Buah(String n, double h, int s) {
        this.nama = n;
        this.harga = h;
        this.stok = s;
    }

    public String getInfo() {
        return nama + "   Rp " + (int)harga + " (stok:" + stok + " kg)";
    }

    public double hitungTotal(int qty) {
        return harga * qty;
    }

    public boolean tersedia(int qty) {
        if (stok >= qty) {
            stok -= qty; // Kurangi stok jika tersedia
            return true;
        } else {
            return false;
        }
    }
}