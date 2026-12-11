package com.example.chuong2.phan1.bai5;

import java.util.Scanner;

public class HCN {
    private static final Scanner SC = new Scanner(System.in);

    int Dai;
    int Rong;

    public HCN() {
        this.Dai = 0;
        this.Rong = 0;
    }

    public HCN(int dai, int rong) {
        this.Dai = dai;
        this.Rong = rong;
    }

    public void nhap_hcn() {
        nhap_hcn(SC);
    }

    public void nhap_hcn(Scanner sc) {
        System.out.print("Nhap chieu dai: ");
        this.Dai = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nhap chieu rong: ");
        this.Rong = Integer.parseInt(sc.nextLine().trim());
    }

    public int dien_tich() {
        return this.Dai * this.Rong;
    }

    public void isSquare() {
        if (this.Dai == this.Rong) {
            System.out.println("Ban Vua Nhap Hinh Vuong");
        } else {
            System.out.println("Ban Vua Nhap Hinh Chu Nhat");
        }
    }

    public void xuat() {
        System.out.println("Chieu dai: " + this.Dai + " | Chieu rong: " + this.Rong);
        System.out.println("Dien tich: " + this.dien_tich());
        this.isSquare();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HCN hcn1 = new HCN();
        System.out.println("--- Nhap kich thuoc HCN ---");
        hcn1.nhap_hcn(sc);
        hcn1.xuat();

        System.out.println("--- Tao HCN bang constructor 2 tham so ---");
        HCN hcn2 = new HCN(5, 5);
        hcn2.xuat();

        sc.close();
    }
}
