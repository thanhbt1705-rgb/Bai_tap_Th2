package com.example.chuong2.phan1.bai8;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Nhap san pham 1 (co giam gia) ---");
        System.out.print("Nhap ten san pham: ");
        String ten1 = sc.nextLine();
        System.out.print("Nhap don gia: ");
        double gia1 = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Nhap giam gia: ");
        double giam1 = Double.parseDouble(sc.nextLine().trim());
        SanPham sp1 = new SanPham(ten1, gia1, giam1);

        System.out.println("--- Nhap san pham 2 (khong giam gia) ---");
        System.out.print("Nhap ten san pham: ");
        String ten2 = sc.nextLine();
        System.out.print("Nhap don gia: ");
        double gia2 = Double.parseDouble(sc.nextLine().trim());
        SanPham sp2 = new SanPham(ten2, gia2);

        System.out.println("\n--- Thong tin san pham 1 ---");
        sp1.xuat();

        System.out.println("--- Thong tin san pham 2 ---");
        sp2.xuat();

        sc.close();
    }
}
