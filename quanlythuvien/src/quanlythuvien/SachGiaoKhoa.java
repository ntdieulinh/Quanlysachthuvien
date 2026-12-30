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
public class SachGiaoKhoa extends Sach {

    private String tinhTrang;

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String tenSach,
                        String tacGia, String nhaXuatBan,
                        int namXuatBan, double donGia, 
                        int soLuong, String tinhTrang) {

        super(maSach, tenSach, tacGia, nhaXuatBan,
                namXuatBan, donGia, soLuong);

        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);

        System.out.print("Tinh trang sach (Moi/Cu): ");
        tinhTrang = sc.nextLine();
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("Cu")) {
            return getDonGia() * getSoLuong() * 0.5;
        }

        return getDonGia() * getSoLuong();
    }

    @Override
    public String toString() {
        return "===== SACH GIAO KHOA =====\n"
                + super.toString()
                + "\nTinh trang: " + tinhTrang
                + "\nThanh tien: " + tinhThanhTien();
    } 
}
