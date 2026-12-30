/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quanlythuvien;

import java.util.Scanner;
import java.io.IOException;
import java.util.NoSuchElementException;
/**
 *
 * @author admin
 */
public class main {

    static Scanner sc = new Scanner(System.in);
    static DSSach ds = new DSSach();

    // Tao doi tuong sach theo loai
    public static Sach nhapSach() {

        System.out.println("1. Sach giao khoa");
        System.out.println("2. Sach tham khao");
        System.out.print("Chon loai sach: ");

        int chon = Integer.parseInt(sc.nextLine());

        Sach s;

        switch (chon) {

            case 1:
                s = new SachGiaoKhoa();
                break;

            case 2:
                s = new SachThamKhao();
                break;

            default:
                throw new IllegalArgumentException(
                        "Loai sach khong hop le!");
        }

        s.nhap(sc);

        return s;
    }

    // Menu
    public static void menu() {

        System.out.println("\n========== QUAN LY THU VIEN ==========");
        System.out.println("1. Them sach");
        System.out.println("2. Sua sach");
        System.out.println("3. Xoa sach");
        System.out.println("4. Tim kiem sach");
        System.out.println("5. Hien thi danh sach");
        System.out.println("6. Tinh tong tien tat ca sach");
        System.out.println("7. Thong ke tong tien tung loai");
        System.out.println("8. Trung binh don gia sach tham khao");
        System.out.println("9. Xuat sach theo nha xuat ban");
        System.out.println("10. Ghi file");
        System.out.println("11. Doc file");
        System.out.println("0. Thoat");
        System.out.println("======================================");

        System.out.print("Nhap lua chon: ");
    }

    public static void main(String[] args) {

        int chon = -1;

        do {

            menu();

            try {

                chon = Integer.parseInt(sc.nextLine());

                switch (chon) {

                    case 1:

                        Sach s = nhapSach();
                        ds.them(s);
                        break;

                    case 2:

                        System.out.print(
                                "Nhap ma sach can sua: ");

                        String maSua = sc.nextLine();

                        ds.sua(maSua, sc);
                        break;

                    case 3:

                        System.out.print(
                                "Nhap ma sach can xoa: ");

                        String maXoa = sc.nextLine();

                        ds.xoa(maXoa);
                        break;

                    case 4:

                        System.out.print(
                                "Nhap ma sach can tim: ");

                        String maTim = sc.nextLine();

                        Sach tim = ds.tim(maTim);

                        System.out.println(tim);
                        break;

                    case 5:

                        ds.hienThi();
                        break;

                    case 6:

                        System.out.println(
                                "Tong tien tat ca sach: "
                                + ds.tongTien());
                        break;

                    case 7:

                        System.out.println(
                                "Tong tien sach giao khoa: "
                                + ds.tongTienSGK());

                        System.out.println(
                                "Tong tien sach tham khao: "
                                + ds.tongTienSTK());
                        break;

                    case 8:

                        System.out.println(
                                "Trung binh don gia sach tham khao: "
                                + ds.trungBinhDonGiaSTK());
                        break;

                    case 9:

                        System.out.print(
                                "Nhap nha xuat ban: ");

                        String nxb = sc.nextLine();

                        ds.xuatTheoNXB(nxb);
                        break;

                    case 10:

                        ds.ghiFile();
                        break;

                    case 11:

                        ds.docFile();
                        break;

                    case 0:

                        System.out.println(
                                "Ket thuc chuong trinh!");
                        break;

                    default:

                        System.out.println(
                                "Lua chon khong hop le!");
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Loi: Vui long nhap so!");

            } catch (NoSuchElementException e) {

                System.out.println(
                        "Loi: " + e.getMessage());

            } catch (IllegalArgumentException e) {

                System.out.println(
                        "Loi: " + e.getMessage());

            } catch (IOException e) {

                System.out.println(
                        "Loi doc/ghi file: " + e.getMessage());

            } catch (Exception e) {

                System.out.println(
                        "Loi: " + e.getMessage());
            }

        } while (chon != 0);

        sc.close();
    }
}
