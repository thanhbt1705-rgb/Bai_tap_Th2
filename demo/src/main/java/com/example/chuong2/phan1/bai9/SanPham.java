package com.example.chuong2.phan1.bai9;

import java.util.Scanner;

public class SanPham {
    private static final Scanner SC = new Scanner(System.in);

    private String tenSp;
    private double donGia;
    private double giamGia;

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

    public String getTenSp() {
        return this.tenSp;
    }

    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }

    public double getDonGia() {
        return this.donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public double getGiamGia() {
        return this.giamGia;
    }

    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }

    private double getThueThuNhap() {
        return this.donGia * 0.1;
    }

    public void nhap() {
        nhap(SC);
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ten san pham: ");
        setTenSp(sc.nextLine());
        System.out.print("Nhap don gia: ");
        setDonGia(Double.parseDouble(sc.nextLine().trim()));
        System.out.print("Nhap giam gia: ");
        setGiamGia(Double.parseDouble(sc.nextLine().trim()));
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
