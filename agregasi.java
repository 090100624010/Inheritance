/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul2;

/**
 *
 * @author Admin
 */
import java.util.List;
import java.util.ArrayList;

class Buku {
    String judul;
    String penulis;

    Buku(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

class Perpustakaan {
    String nama;
    List<Buku> daftarBuku; 

    Perpustakaan(String nama) {
        this.nama = nama;
        this.daftarBuku = new ArrayList<>();
    }

    void tambahBuku(Buku b) {
        daftarBuku.add(b);
    }

    void tampilkanBuku() {
        System.out.println("Daftar Buku di " + nama + ":");
        for (Buku b : daftarBuku) {
            System.out.println("- " + b.judul + " oleh " + b.penulis);
        }
    }
}

public class agregasi {
    public static void main(String[] args) {
        // Buku bisa dibuat tanpa perpustakaan (eksis sendiri)
        Buku b1 = new Buku("Pemrograman Java", "Andi");
        Buku b2 = new Buku("Algoritma", "Budi");
        Buku b3 = new Buku("Basis Data", "Citra");

        Perpustakaan p = new Perpustakaan("Perpustakaan UINSA");

        p.tambahBuku(b1);
        p.tambahBuku(b2);
        p.tambahBuku(b3);

        p.tampilkanBuku();
    }
}

