package com.example.chuong2;

import java.util.Scanner;

public class demo1 {
    String hoten;
    int tuoi;

    public demo1() {
        System.out.println("Anh 7 mai dinh");
    }

    public demo1(String hoten, int tuoi) {
        this.hoten = hoten;
        this.tuoi = tuoi;
    }

    void nhap(Scanner sc) {
        System.out.print("Nhap ho ten: ");
        this.hoten = sc.nextLine();
        System.out.print("Nhap tuoi: ");
        this.tuoi = Integer.parseInt(sc.nextLine());
    }

    void in() {
        System.out.println("Ho ten: " + this.hoten);
        System.out.println("Tuoi: " + this.tuoi);
    }

    void hienthi() {
        System.out.println("Ho ten: " + this.hoten + " - Tuoi: " + this.tuoi);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        demo1 a = new demo1();
        a.nhap(sc);
        a.in();

        System.out.println("-----------------");

        demo1 b = new demo1("Anh 7", 41);
        b.hienthi();

        sc.close();
    }
}