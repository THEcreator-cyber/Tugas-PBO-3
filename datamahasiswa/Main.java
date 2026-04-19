package datamahasiswa;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nama : ");
        String nama = sc.nextLine();
        System.out.print("NIM  : ");
        String nim = sc.nextLine();
        System.out.print("Jml MK: ");
        int jmlMK = sc.nextInt();

        Mahasiswa mhs = new Mahasiswa(nama, nim, jmlMK);
        mhs.inputNilai(sc);
        mhs.tampilRapor();
    }
}