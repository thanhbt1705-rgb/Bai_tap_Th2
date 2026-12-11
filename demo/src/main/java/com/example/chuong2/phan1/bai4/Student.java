package com.example.chuong2.phan1.bai4;

import java.util.Scanner;

public class Student {
    private String ten;
    private double diemToan;
    private double diemHoa;

    public Student() {
    }

    public Student(String ten, double diemToan, double diemHoa) {
        this.ten = ten;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }

    public String getTen() {
        return this.ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public double getDiemToan() {
        return this.diemToan;
    }

    public void setDiemToan(double diemToan) {
        this.diemToan = diemToan;
    }

    public double getDiemHoa() {
        return this.diemHoa;
    }

    public void setDiemHoa(double diemHoa) {
        this.diemHoa = diemHoa;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ten sinh vien: ");
        this.ten = sc.nextLine();
        System.out.print("Nhap diem Toan: ");
        this.diemToan = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Nhap diem Hoa: ");
        this.diemHoa = Double.parseDouble(sc.nextLine().trim());
    }

    public double tinhDiemTrungBinh() {
        return (this.diemToan + this.diemHoa) / 2.0;
    }

    public void xuat() {
        System.out.println("Sinh vien: " + this.ten);
        System.out.println("Diem Toan: " + this.diemToan);
        System.out.println("Diem Hoa: " + this.diemHoa);
        System.out.printf("Diem trung binh: %.2f%n", this.tinhDiemTrungBinh());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten sinh vien: ");
        String ten = sc.nextLine();
        System.out.print("Nhap diem Toan: ");
        double diemToan = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Nhap diem Hoa: ");
        double diemHoa = Double.parseDouble(sc.nextLine().trim());

        Student sv = new Student(ten, diemToan, diemHoa);
        System.out.println("--- Thong tin sinh vien ---");
        sv.xuat();

        sc.close();
    }
}
