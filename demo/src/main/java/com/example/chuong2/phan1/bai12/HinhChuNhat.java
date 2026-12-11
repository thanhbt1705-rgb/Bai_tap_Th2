package com.example.chuong2.phan1.bai12;

import java.util.Scanner;

public class HinhChuNhat {
    private double chieuDai = 1.0;
    private double chieuRong = 1.0;

    public HinhChuNhat() {
    }

    public HinhChuNhat(double chieuDai, double chieuRong) {
        setChieuDai(chieuDai);
        setChieuRong(chieuRong);
    }

    public double getChieuDai() {
        return this.chieuDai;
    }

    public boolean setChieuDai(double chieuDai) {
        if (chieuDai > 0) {
            this.chieuDai = chieuDai;
            return true;
        } else {
            System.out.println("Loi: Chieu dai phai lon hon 0!");
            return false;
        }
    }

    public double getChieuRong() {
        return this.chieuRong;
    }

    public boolean setChieuRong(double chieuRong) {
        if (chieuRong > 0) {
            this.chieuRong = chieuRong;
            return true;
        } else {
            System.out.println("Loi: Chieu rong phai lon hon 0!");
            return false;
        }
    }

    public void nhap(Scanner sc) {
        while (true) {
            System.out.print("Nhap chieu dai (> 0): ");
            double d = Double.parseDouble(sc.nextLine().trim());
            if (setChieuDai(d)) {
                break;
            }
        }

        while (true) {
            System.out.print("Nhap chieu rong (> 0): ");
            double r = Double.parseDouble(sc.nextLine().trim());
            if (setChieuRong(r)) {
                break;
            }
        }
    }

    public double tinhChuVi() {
        return 2 * (this.chieuDai + this.chieuRong);
    }

    public double tinhDienTich() {
        return this.chieuDai * this.chieuRong;
    }

    public boolean kiemTraHinhVuong() {
        return this.chieuDai == this.chieuRong;
    }

    public void xuat() {
        System.out.println("Chieu dai: " + this.chieuDai + " | Chieu rong: " + this.chieuRong);
        System.out.println("Chu vi: " + this.tinhChuVi());
        System.out.println("Dien tich: " + this.tinhDienTich());
        System.out.println("La hinh vuong? " + (this.kiemTraHinhVuong() ? "Dung" : "Sai"));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HinhChuNhat hcn1 = new HinhChuNhat();
        System.out.println("--- Hinh chu nhat mac dinh ---");
        hcn1.xuat();

        HinhChuNhat hcn2 = new HinhChuNhat();
        System.out.println("\n--- Nhap hinh chu nhat moi ---");
        hcn2.nhap(sc);
        System.out.println("--- Ket qua ---");
        hcn2.xuat();

        sc.close();
    }
}
