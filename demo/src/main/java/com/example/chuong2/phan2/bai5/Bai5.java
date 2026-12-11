package com.example.chuong2.phan2.bai5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Bai5 {
    private static final ArrayList<String> list = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        while (true) {
            System.out.println("\n========= MENU =========");
            System.out.println("1. Nhap danh sach ho va ten");
            System.out.println("2. Xuat danh sach vua nhap");
            System.out.println("3. Xuat danh sach ngau nhien");
            System.out.println("4. Sap xep giam dan va xuat danh sach");
            System.out.println("5. Tim va xoa ho ten nhap tu ban phim");
            System.out.println("6. Ket thuc");
            System.out.print("Chon chuc nang (1-6): ");

            int chon;
            try {
                chon = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so tu 1 den 6!");
                continue;
            }

            switch (chon) {
                case 1:
                    nhap();
                    break;
                case 2:
                    xuat();
                    break;
                case 3:
                    ngaunhien();
                    break;
                case 4:
                    sapxep();
                    break;
                case 5:
                    xoa();
                    break;
                case 6:
                    System.out.println("Ket thuc chuong trinh.");
                    sc.close();
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }

    public static void nhap() {
        System.out.print("Nhap so luong ho ten muon them: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap ho ten thu " + (i + 1) + ": ");
            list.add(sc.nextLine());
        }
    }

    public static void xuat() {
        if (list.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        System.out.println("--- Danh sach ho va ten ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i));
        }
    }

    public static void ngaunhien() {
        Collections.shuffle(list);
        System.out.println("Danh sach sau khi hoan doi ngau nhien:");
        xuat();
    }

    public static void sapxep() {
        Collections.sort(list);
        Collections.reverse(list);
        System.out.println("Danh sach sau khi sap xep giam dan:");
        xuat();
    }

    public static void xoa() {
        System.out.print("Nhap ho ten can xoa: ");
        String tenCanXoa = sc.nextLine();
        boolean found = false;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equalsIgnoreCase(tenCanXoa)) {
                list.remove(i);
                found = true;
                System.out.println("Da xoa '" + tenCanXoa + "' khoi danh sach.");
                break;
            }
        }
        if (!found) {
            System.out.println("Khong tim thay '" + tenCanXoa + "' trong danh sach.");
        }
    }
}
