package com.example.chuong2.phan2.bai1;

import java.util.ArrayList;
import java.util.Scanner;

public class Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        System.out.print("Nhap so luong phan tu n: ");
        int n = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu " + (i + 1) + ": ");
            list.add(Integer.parseInt(sc.nextLine().trim()));
        }

        System.out.println("Danh sach vua nhap: " + list);
        System.out.println("So luong phan tu trong danh sach: " + list.size());
        sc.close();
    }
}
