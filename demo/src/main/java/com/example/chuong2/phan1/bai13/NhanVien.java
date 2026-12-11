package com.example.chuong2.phan1.bai13;

import java.util.Scanner;

public class NhanVien {
    private String maNhanVien;
    private String hoTen;
    private double luongCoBan;
    private int soNgayCong;

    public NhanVien() {
    }

    public NhanVien(String maNhanVien, String hoTen, double luongCoBan, int soNgayCong) {
        this.maNhanVien = maNhanVien;
        this.hoTen = hoTen;
        setLuongCoBan(luongCoBan);
        setSoNgayCong(soNgayCong);
    }

    public String getMaNhanVien() {
        return this.maNhanVien;
    }

    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }

    public String getHoTen() {
        return this.hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public double getLuongCoBan() {
        return this.luongCoBan;
    }

    public boolean setLuongCoBan(double luongCoBan) {
        if (luongCoBan > 0) {
            this.luongCoBan = luongCoBan;
            return true;
        } else {
            System.out.println("Loi: Luong co ban phai lon hon 0!");
            return false;
        }
    }

    public int getSoNgayCong() {
        return this.soNgayCong;
    }

    public boolean setSoNgayCong(int soNgayCong) {
        if (soNgayCong >= 0 && soNgayCong <= 31) {
            this.soNgayCong = soNgayCong;
            return true;
        } else {
            System.out.println("Loi: So ngay cong chi nhan gia tri tu 0 den 31!");
            return false;
        }
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ma nhan vien: ");
        setMaNhanVien(sc.nextLine());
        System.out.print("Nhap ho ten: ");
        setHoTen(sc.nextLine());

        while (true) {
            System.out.print("Nhap luong co ban (> 0): ");
            double lcb = Double.parseDouble(sc.nextLine().trim());
            if (setLuongCoBan(lcb)) {
                break;
            }
        }

        while (true) {
            System.out.print("Nhap so ngay cong (0 - 31): ");
            int ngay = Integer.parseInt(sc.nextLine().trim());
            if (setSoNgayCong(ngay)) {
                break;
            }
        }
    }

    public double tinhLuongThucLinh() {
        return this.luongCoBan * this.soNgayCong / 26.0;
    }

    public void hienthi() {
        System.out.println("Ma nhan vien: " + this.maNhanVien);
        System.out.println("Ho ten: " + this.hoTen);
        System.out.printf("Luong co ban: %.2f%n", this.luongCoBan);
        System.out.println("So ngay cong: " + this.soNgayCong);
        System.out.printf("Luong thuc linh: %.2f%n", this.tinhLuongThucLinh());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        NhanVien nv = new NhanVien();
        System.out.println("--- Nhap thong tin nhan vien ---");
        nv.nhap(sc);

        System.out.println("\n--- Thong tin luong nhan vien ---");
        nv.hienthi();

        sc.close();
    }
}
