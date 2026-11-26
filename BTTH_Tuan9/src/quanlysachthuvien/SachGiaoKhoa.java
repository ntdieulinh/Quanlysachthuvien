/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quanlysachthuvien;

/**
 *
 * @author admin
 */
import java.util.Scanner;

public class SachGiaoKhoa extends Sach {

    private String tinhTrang;

    // Constructor khong tham so
    public SachGiaoKhoa() {
        super();
    }

    // Constructor co tham so
    public SachGiaoKhoa(String maSach, String ngayNhap,
            double donGia, int soLuong,
            String nhaXuatBan, String tinhTrang) {

        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }

    // Nhap thong tin sach giao khoa
    @Override
    public void nhap(Scanner sc) {
        System.out.println("\n--- NHAP SACH GIAO KHOA ---");

        super.nhap(sc);

        System.out.print("Nhap tinh trang (Moi/Cu): ");
        tinhTrang = sc.nextLine();
    }

    // Tinh thanh tien
    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("Moi")) {
            return soLuong * donGia;
        } else {
            return soLuong * donGia * 0.5;
        }
    }

    // Xuat thong tin
    @Override
    public void xuat() {
        System.out.println("\n--- SACH GIAO KHOA ---");
        super.xuat();
        System.out.println("Tinh trang: " + tinhTrang);
    }
}
