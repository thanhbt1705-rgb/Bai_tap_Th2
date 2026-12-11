package com.example.chuong2.phan1.bai7;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SanPham sp1 = new SanPham();
        SanPham sp2 = new SanPham();

        System.out.println("--- Nhap thong tin san pham 1 ---");
        sp1.nhap(sc);
        System.out.println("--- Nhap thong tin san pham 2 ---");
        sp2.nhap(sc);

        System.out.println("--- Thong tin san pham 1 ---");
        sp1.xuat();
        System.out.println("--- Thong tin san pham 2 ---");
        sp2.xuat();

        sc.close();
    }
}
