/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul2;

/**
 *
 * @author Admin
 */
class kendaraan {
    int harga = 500000000;
}

class mobil extends kendaraan {
    int pajak = 10000000;
}

public class inheritance {
    public static void main(String[] args) {
        mobil k = new mobil();
        System.out.println("harga mobil adalah " +k.harga);
        System.out.println("pajak yang harus di bayar adalah " +k.pajak);
    }
}
