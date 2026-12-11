package com.example.chuong2.phan2.bai2;

import java.util.ArrayList;
import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> list = new ArrayList<>();

        System.out.print("Nhap so luong phan tu n: ");
        int n = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap so thuc thu " + (i + 1) + ": ");
            list.add(Double.parseDouble(sc.nextLine().trim()));
        }

        System.out.println("Danh sach vua nhap: " + list);

        double tong = 0;
        for (double x : list) {
            tong += x;
        }
        double trungBinh = list.isEmpty() ? 0 : tong / list.size();

        System.out.println("Tong cac phan tu: " + tong);
        System.out.println("Trung binh cong: " + trungBinh);
        sc.close();
    }
}
