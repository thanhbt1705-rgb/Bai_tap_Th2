package com.example.chuong2.phan1.bai8;

import java.util.Scanner;

public class SanPham {
    private static final Scanner SC = new Scanner(System.in);

    public String tenSp;
    public double donGia;
    public double giamGia;

    public SanPham() {
    }

    public SanPham(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    public SanPham(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    private double getThueThuNhap() {
        return this.donGia * 0.1;
    }

    public void nhap() {
        nhap(SC);
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ten san pham: ");
        this.tenSp = sc.nextLine();
        System.out.print("Nhap don gia: ");
        this.donGia = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Nhap giam gia: ");
        this.giamGia = Double.parseDouble(sc.nextLine().trim());
    }

    public void xuat() {
        System.out.println("Ten san pham: " + this.tenSp);
        System.out.println("Don gia: " + this.donGia);
        System.out.println("Giam gia: " + this.giamGia);
        System.out.println("Thue nhap khau: " + this.getThueThuNhap());
    }

    public static void main(String[] args) {
        Main.main(args);
    }
}
