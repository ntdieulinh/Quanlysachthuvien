/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quanlysachthuvien;

/**
 *
 * @author admin
 */
import java.util.ArrayList;
import java.util.Scanner;

public class main {
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<SachGiaoKhoa> dsSGK = new ArrayList<>();
        ArrayList<SachThamKhao> dsSTK = new ArrayList<>();

        int chon;

        do {
            System.out.println("\n========== QUAN LY SACH THU VIEN ==========");
            System.out.println("1. Nhap sach giao khoa");
            System.out.println("2. Nhap sach tham khao");
            System.out.println("3. Xuat danh sach sach giao khoa");
            System.out.println("4. Xuat danh sach sach tham khao");
            System.out.println("5. Tinh tong thanh tien sach giao khoa");
            System.out.println("6. Tinh tong thanh tien sach tham khao");
            System.out.println("7. Tinh trung binh don gia sach tham khao");
            System.out.println("8. Xuat sach giao khoa cua NXB X");
            System.out.println("9. Tinh tong tien tat ca sach trong thu vien");
            System.out.println("0. Thoat");
            System.out.print("Nhap lua chon: ");

            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {

                case 1 -> {
                    System.out.print("Nhap so luong sach giao khoa: ");
                    int n = Integer.parseInt(sc.nextLine());

                    for (int i = 0; i < n; i++) {
                        System.out.println("\nSach giao khoa thu " + (i + 1));

                        SachGiaoKhoa sach = new SachGiaoKhoa();
                        sach.nhap(sc);

                        dsSGK.add(sach);
                    }
                }

                case 2 -> {
                    System.out.print("Nhap so luong sach tham khao: ");
                    int n = Integer.parseInt(sc.nextLine());

                    for (int i = 0; i < n; i++) {
                        System.out.println("\nSach tham khao thu " + (i + 1));

                        SachThamKhao sach = new SachThamKhao();
                        sach.nhap(sc);

                        dsSTK.add(sach);
                    }
                }

                case 3 -> {
                    System.out.println("\n===== DANH SACH SACH GIAO KHOA =====");

                    for (SachGiaoKhoa sach : dsSGK) {
                        sach.xuat();
                    }
                }

                case 4 -> {
                    System.out.println("\n===== DANH SACH SACH THAM KHAO =====");

                    for (SachThamKhao sach : dsSTK) {
                        sach.xuat();
                    }
                }

                case 5 -> {
                    double tong = 0;

                    for (SachGiaoKhoa sach : dsSGK) {
                        tong += sach.tinhThanhTien();
                    }

                    System.out.println("Tong thanh tien sach giao khoa: " + tong);
                }

                case 6 -> {
                    double tong = 0;

                    for (SachThamKhao sach : dsSTK) {
                        tong += sach.tinhThanhTien();
                    }

                    System.out.println("Tong thanh tien sach tham khao: " + tong);
                }

                case 7 -> {
                    double tong = 0;

                    for (SachThamKhao sach : dsSTK) {
                        tong += sach.getDonGia();
                    }

                    if (dsSTK.isEmpty()) {
                        System.out.println("Danh sach sach tham khao rong!");
                    } else {
                        double trungBinh = tong / dsSTK.size();

                        System.out.println("Trung binh don gia sach tham khao: "
                                + trungBinh);
                    }
                }

                case 8 -> {
                    System.out.println("\n===== SACH GIAO KHOA CUA NXB X =====");

                    boolean timThay = false;

                    for (SachGiaoKhoa sach : dsSGK) {
                        if (sach.getNhaXuatBan().equalsIgnoreCase("X")) {
                            sach.xuat();
                            timThay = true;
                        }
                    }

                    if (!timThay) {
                        System.out.println("Khong tim thay sach cua NXB X!");
                    }
                }

                case 9 -> {

                    double tongTien = 0;

                    // Tinh tien tat ca sach giao khoa
                    for (SachGiaoKhoa sach : dsSGK) {
                        tongTien += sach.tinhThanhTien();
                    }

                    // Tinh tien tat ca sach tham khao
                    for (SachThamKhao sach : dsSTK) {
                        tongTien += sach.tinhThanhTien();
                    }

                    System.out.println("\n===== TONG TIEN TOAN BO SACH =====");
                    System.out.println("Tong tien: " + tongTien + " VND");
                }

                case 0 -> System.out.println("Ket thuc chuong trinh!");

                default -> System.out.println("Lua chon khong hop le!");
            }

        } while (chon != 0);

        sc.close();
    }
}
