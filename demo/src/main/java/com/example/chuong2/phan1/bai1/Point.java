package com.example.chuong2.phan1.bai1;

import java.util.Scanner;

public class Point {
    // Khai bao thuoc tinh (Attribute)
    private int x;
    private int y;

    // Constructor mac dinh khoi tao = 0
    public Point() {
        this.x = 0;
        this.y = 0;
    }

    // Constructor co tham so
    public Point(int x, int y) {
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

    // Phuong thuc khoi gan gia tri
    public void khoi_gan(int a, int b) {
        this.x = a;
        this.y = b;
    }

    // Phuong thuc di chuyen diem
    public void di_chuyen(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    // Phuong thuc nhap toa do tu ban phim
    public void nhap(Scanner sc) {
        System.out.print("Nhap tung do x: ");
        int a = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nhap hoanh do y: ");
        int b = Integer.parseInt(sc.nextLine().trim());
        khoi_gan(a, b);
    }

    // Phuong thuc hien thi toa do
    public void hien_thi() {
        System.out.print("Toa do: ");
        System.out.print("(x, y) = (" + x + ", " + y + ")\n");
    }

    // Ham main
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Point p1 = new Point();
        System.out.println("--- Toa do ban dau ---");
        p1.hien_thi();

        System.out.println("--- Nhap toa do moi cho p1 ---");
        p1.nhap(sc);
        p1.hien_thi();

        System.out.println("--- Di chuyen p1 ---");
        System.out.print("Nhap do dich chuyen dx: ");
        int dx = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nhap do dich chuyen dy: ");
        int dy = Integer.parseInt(sc.nextLine().trim());
        p1.di_chuyen(dx, dy);
        p1.hien_thi();

        sc.close();
    }
}
