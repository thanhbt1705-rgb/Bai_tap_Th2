package com.example.chuong2.phan1.bai9;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SanPham sp1 = new SanPham();
        System.out.println("--- Nhap thong tin san pham 1 (su dung setter) ---");
        sp1.nhap(sc);

        System.out.println("--- Nhap thong tin san pham 2 (khong giam gia) ---");
        System.out.print("Nhap ten san pham: ");
        String ten2 = sc.nextLine();
        System.out.print("Nhap don gia: ");
        double gia2 = Double.parseDouble(sc.nextLine().trim());
        SanPham sp2 = new SanPham(ten2, gia2);

        System.out.println("\n--- Thong tin san pham 1 ---");
        sp1.xuat();

        System.out.println("--- Thong tin san pham 2 ---");
        System.out.println("Ten SP (qua getter): " + sp2.getTenSp());
        sp2.xuat();

        sc.close();
    }
}
