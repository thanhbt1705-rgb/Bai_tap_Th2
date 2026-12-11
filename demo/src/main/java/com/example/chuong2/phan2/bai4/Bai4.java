package com.example.chuong2.phan2.bai4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Bai4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        System.out.print("Nhap so luong phan tu n: ");
        int n = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap so nguyen thu " + (i + 1) + ": ");
            list.add(Integer.parseInt(sc.nextLine().trim()));
        }

        Collections.sort(list);
        System.out.println("Danh sach sap xep tang dan: " + list);

        Collections.sort(list, Collections.reverseOrder());
        System.out.println("Danh sach sap xep giam dan: " + list);
        sc.close();
    }
}
