package com.example.chuong2.phan1.bai10;

import java.util.Scanner;

public class SinhVien {
    private String maSinhVien;
    private String hoTen;
    private int tuoi;
    private double diemTrungBinh;

    public SinhVien() {
    }

    public SinhVien(String maSinhVien, String hoTen, int tuoi, double diemTrungBinh) {
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        setTuoi(tuoi);
        setDiemTrungBinh(diemTrungBinh);
    }

    public String getMaSinhVien() {
        return this.maSinhVien;
    }

    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    public String getHoTen() {
        return this.hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getTuoi() {
        return this.tuoi;
    }

    public boolean setTuoi(int tuoi) {
        if (tuoi >= 18 && tuoi <= 100) {
            this.tuoi = tuoi;
            return true;
        } else {
            System.out.println("Loi: Tuoi phai nam trong khoang tu 18 den 100!");
            return false;
        }
    }

    public double getDiemTrungBinh() {
        return this.diemTrungBinh;
    }

    public boolean setDiemTrungBinh(double diemTrungBinh) {
        if (diemTrungBinh >= 0.0 && diemTrungBinh <= 10.0) {
            this.diemTrungBinh = diemTrungBinh;
            return true;
        } else {
            System.out.println("Loi: Diem trung binh phai nam trong khoang tu 0.0 den 10.0!");
            return false;
        }
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ma sinh vien: ");
        setMaSinhVien(sc.nextLine());
        System.out.print("Nhap ho ten: ");
        setHoTen(sc.nextLine());

        while (true) {
            System.out.print("Nhap tuoi (18 - 100): ");
            int t = Integer.parseInt(sc.nextLine().trim());
            if (setTuoi(t)) {
                break;
            }
        }

        while (true) {
            System.out.print("Nhap diem trung binh (0.0 - 10.0): ");
            double d = Double.parseDouble(sc.nextLine().trim());
            if (setDiemTrungBinh(d)) {
                break;
            }
        }
    }

    public String xepLoaiHocLuc() {
        if (this.diemTrungBinh >= 8.0) {
            return "Gioi";
        } else if (this.diemTrungBinh >= 6.5) {
            return "Kha";
        } else if (this.diemTrungBinh >= 5.0) {
            return "Trung binh";
        } else {
            return "Yeu";
        }
    }

    public void hienThiThongTin() {
        System.out.println("Ma sinh vien: " + this.maSinhVien);
        System.out.println("Ho ten: " + this.hoTen);
        System.out.println("Tuoi: " + this.tuoi);
        System.out.println("Diem trung binh: " + this.diemTrungBinh);
        System.out.println("Xep loai hoc luc: " + this.xepLoaiHocLuc());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SinhVien sv1 = new SinhVien();
        System.out.println("--- Nhap thong tin sinh vien ---");
        sv1.nhap(sc);

        System.out.println("\n--- Thong tin sinh vien ---");
        sv1.hienThiThongTin();

        sc.close();
    }
}
