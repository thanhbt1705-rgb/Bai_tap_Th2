package com.example.chuong2.phan1.bai2;

import java.util.Scanner;

public class Employee {
    private String hoTen;
    private String cccd;

    public Employee() {
    }

    public Employee(String hoTen, String cccd) {
        this.hoTen = hoTen;
        this.cccd = cccd;
    }

    public String getHoTen() {
        return this.hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getCccd() {
        return this.cccd;
    }

    public void setCccd(String cccd) {
        this.cccd = cccd;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ho ten: ");
        this.hoTen = sc.nextLine();
        System.out.print("Nhap can cuoc cong dan: ");
        this.cccd = sc.nextLine();
    }

    public void xuat() {
        System.out.println("Ho ten: " + this.hoTen);
        System.out.println("CCCD: " + this.cccd);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee emp1 = new Employee();
        System.out.println("--- Nhap thong tin nhan vien ---");
        emp1.nhap(sc);

        System.out.println("--- Thong tin nhan vien ---");
        emp1.xuat();

        
    }
}
