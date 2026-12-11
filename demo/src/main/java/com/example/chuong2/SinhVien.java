package com.example.chuong2;

import java.util.Scanner;

public class SinhVien {
    // 1. Thuộc tính
    int maSV;
    String hoTen;

    
    public SinhVien() {
    }

    // Constructor có tham số
    public SinhVien(int maSV, String hoTen) {
        this.maSV = maSV;
        this.hoTen = hoTen;
    }

    // 3. Phương thức nhập thông tin sinh viên
    void nhap(Scanner sc) {
        System.out.print("Nhap ma SV: ");
        this.maSV = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap ho ten: ");
        this.hoTen = sc.nextLine();
    }

    // 4. Phương thức xuất (hiển thị) thông tin sinh viên
    void hienthi() {
        System.out.println("Ma SV: " + this.maSV);
        System.out.println("Ho ten: " + this.hoTen);
    }

    // 5. Hàm main
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập và xuất sinh viên 1 từ bàn phím
        SinhVien sv1 = new SinhVien();
        System.out.println("--- Nhap thong tin sinh vien 1 ---");
        sv1.nhap(sc);
        
        System.out.println("--- Thong tin sinh vien 1 ---");
        sv1.hienthi();

        // Tạo sinh viên 2 bằng constructor có tham số rồi xuất
        SinhVien sv2 = new SinhVien();
        System.out.println("--- Thong tin sinh vien 2 ---");
        sv2.nhap(sc);

        System.out.println("--- Thong tin sinh vien 2 ---");
        sv2.hienthi();
 
    }
}