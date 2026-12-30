/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quanlythuvien;

import java.util.Scanner;

/**
 *
 * @author admin
 */
public class SachThamKhao extends Sach {

    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String tenSach,
                        String tacGia, String nhaXuatBan,
                        int namXuatBan, double donGia,
                        int soLuong, double thue) {

        super(maSach, tenSach, tacGia, nhaXuatBan, 
                namXuatBan, donGia, soLuong);

        this.thue = thue;
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);

        System.out.print("Nhap thue (%): ");
        thue = Double.parseDouble(sc.nextLine());
    }

    @Override
    public double tinhThanhTien() {
        return getDonGia() * getSoLuong()
                * (1 + thue / 100);
    }

    @Override
    public String toString() {
        return "===== SACH THAM KHAO =====\n"
                + super.toString()
                + "\nThue: " + thue + "%"
                + "\nThanh tien: " + tinhThanhTien();
    }
}
