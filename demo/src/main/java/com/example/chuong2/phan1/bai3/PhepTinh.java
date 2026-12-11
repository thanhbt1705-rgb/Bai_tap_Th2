package com.example.chuong2.phan1.bai3;

import java.util.Scanner;

public class PhepTinh {
    private int x;
    private int y;

    public PhepTinh() {
    }

    public PhepTinh(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return this.x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return this.y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap x: ");
        this.x = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nhap y: ");
        this.y = Integer.parseInt(sc.nextLine().trim());
    }

    public int tinhTong() {
        return this.x + this.y;
    }

    public void xuat() {
        System.out.println("Tong 2 so " + this.x + " + " + this.y + " = " + this.tinhTong());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap x: ");
        int x = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nhap y: ");
        int y = Integer.parseInt(sc.nextLine().trim());

        PhepTinh pt = new PhepTinh(x, y);
        pt.xuat();

        sc.close();
    }
}
