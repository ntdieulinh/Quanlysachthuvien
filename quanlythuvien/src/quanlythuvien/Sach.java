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
public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tenSach;
    private String tacGia;
    private String nhaXuatBan;
    private int namXuatBan;
    private double donGia;
    private int soLuong;

    // constructor khong co tham so
    public Sach() {
    }
    
    // constructor co tham so
    public Sach(String maSach, String tenSach, String tacGia, 
                    String nhaXuatBan, int namXuatBan, 
                    double donGia, int soLuong) {

        this.maSach = maSach;
        this.tenSach = tenSach;
        this.tacGia = tacGia;
        this.nhaXuatBan = nhaXuatBan;
        this.namXuatBan = namXuatBan;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    // getter
    public String getMaSach() {
        return maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public String getTacGia() {
        return tacGia;
    }
    
    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public double getDonGia() {
        return donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    // setter
    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = tacGia;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }
    
    public void setNamXuatBan(int namXuatBan) {
        this.namXuatBan = namXuatBan;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    // nhap thong tin sach
    public void nhap(Scanner sc) {

        System.out.print("Nhap ma sach: ");
        maSach = sc.nextLine();

        System.out.print("Nhap ten sach: ");
        tenSach = sc.nextLine();

        System.out.print("Nhap tac gia: ");
        tacGia = sc.nextLine();

        System.out.print("Nhap nha xuat ban: ");
        nhaXuatBan = sc.nextLine();

        System.out.print("Nhap nam xuat ban: ");
        namXuatBan = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap don gia: ");
        donGia = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap so luong: ");
        soLuong = Integer.parseInt(sc.nextLine());
}
    
    @Override
        public abstract double tinhThanhTien();
    
    // hien thi thong tin
    @Override
    public String toString() {
        return "Ma sach: " + maSach
                + "\nTen sach: " + tenSach
                + "\nTac gia: " + tacGia
                + "\nNha xuat ban: " + nhaXuatBan
                + "\nNam xuat ban: " + namXuatBan
                + "\nDon gia: " + donGia
                + "\nSo luong: " + soLuong;
    }
}
