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

public class SachThamKhao extends Sach {

    private double thue;

    // Constructor khong tham so
    public SachThamKhao() {
        super();
    }

    // Constructor co tham so
    public SachThamKhao(String maSach, String ngayNhap,
            double donGia, int soLuong,
            String nhaXuatBan, double thue) {

        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }

    // Nhap thong tin sach tham khao
    @Override
    public void nhap(Scanner sc) {
        System.out.println("\n--- NHAP SACH THAM KHAO ---");

        super.nhap(sc);

        System.out.print("Nhap thue: ");
        thue = Double.parseDouble(sc.nextLine());
    }

    // Tinh thanh tien
    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }

    // Xuat thong tin
    @Override
    public void xuat() {
        System.out.println("\n--- SACH THAM KHAO ---");
        super.xuat();
        System.out.println("Thue: " + thue);
    }
}
