package com.example.chuong2.phan1.bai11;

import java.util.Scanner;

public class SanPham {
    private String maSanPham;
    private String tenSanPham;
    private double donGia;
    private int soLuongTonKho;

    public SanPham() {
    }

    public SanPham(String maSanPham, String tenSanPham, double donGia, int soLuongTonKho) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        setDonGia(donGia);
        setSoLuongTonKho(soLuongTonKho);
    }

    public String getMaSanPham() {
        return this.maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getTenSanPham() {
        return this.tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public double getDonGia() {
        return this.donGia;
    }

    public boolean setDonGia(double donGia) {
        if (donGia > 0) {
            this.donGia = donGia;
            return true;
        } else {
            System.out.println("Loi: Don gia phai lon hon 0!");
            return false;
        }
    }

    public int getSoLuongTonKho() {
        return this.soLuongTonKho;
    }

    public boolean setSoLuongTonKho(int soLuongTonKho) {
        if (soLuongTonKho >= 0) {
            this.soLuongTonKho = soLuongTonKho;
            return true;
        } else {
            System.out.println("Loi: So luong ton kho khong duoc nho hon 0!");
            return false;
        }
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ma san pham: ");
        setMaSanPham(sc.nextLine());
        System.out.print("Nhap ten san pham: ");
        setTenSanPham(sc.nextLine());

        while (true) {
            System.out.print("Nhap don gia (> 0): ");
            double gia = Double.parseDouble(sc.nextLine().trim());
            if (setDonGia(gia)) {
                break;
            }
        }

        while (true) {
            System.out.print("Nhap so luong ton kho (>= 0): ");
            int sl = Integer.parseInt(sc.nextLine().trim());
            if (setSoLuongTonKho(sl)) {
                break;
            }
        }
    }

    public double tinhTongGiaTriTonKho() {
        return this.donGia * this.soLuongTonKho;
    }

    public void banHang(int soLuongBan) {
        if (soLuongBan <= 0) {
            System.out.println("Loi: So luong ban phai lon hon 0!");
            return;
        }
        if (this.soLuongTonKho >= soLuongBan) {
            this.soLuongTonKho -= soLuongBan;
            System.out.println("Ban thanh cong " + soLuongBan + " san pham " + this.tenSanPham
                    + ". Ton kho con lai: " + this.soLuongTonKho);
        } else {
            System.out.println("Het hang! Ton kho hien tai (" + this.soLuongTonKho
                    + ") khong du de ban " + soLuongBan + " san pham.");
        }
    }

    public void hienThiThongTin() {
        System.out.println("Ma SP: " + this.maSanPham + " | Ten SP: " + this.tenSanPham
                + " | Don gia: " + this.donGia + " | Ton kho: " + this.soLuongTonKho
                + " | Tong gia tri ton kho: " + this.tinhTongGiaTriTonKho());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SanPham sp = new SanPham();
        System.out.println("--- Nhap thong tin san pham ---");
        sp.nhap(sc);

        System.out.println("\n--- Thong tin san pham ---");
        sp.hienThiThongTin();

        System.out.print("\nNhap so luong muon ban: ");
        int slBan = Integer.parseInt(sc.nextLine().trim());
        sp.banHang(slBan);

        System.out.println("--- Thong tin sau khi ban ---");
        sp.hienThiThongTin();

        sc.close();
    }
}
