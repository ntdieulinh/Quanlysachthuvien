/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quanlythuvien;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 *
 * @author admin
 */
public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    // Them sach
    public void them(Sach s) {

        if (s == null) {
            throw new IllegalArgumentException(
                    "Sach khong duoc rong!");
        }

        for (Sach x : ds) {
            if (x.getMaSach().equalsIgnoreCase(s.getMaSach())) {
                throw new IllegalArgumentException(
                        "Ma sach da ton tai!");
            }
        }

        kiemTraSach(s);
        ds.add(s);

        System.out.println("Them sach thanh cong!");
    }

    // Kiem tra du lieu
    public void kiemTraSach(Sach s) {

        if (s.getMaSach() == null
                || s.getMaSach().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Ma sach khong duoc rong!");
        }

        if (s.getNhaXuatBan() == null
            || s.getNhaXuatBan().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nha xuat ban khong duoc rong!");
}
        
        if (s.getNamXuatBan() <= 0) {
            throw new IllegalArgumentException(
                    "Nam xuat ban khong hop le!");
        }

        if (s.getSoLuong() < 0) {
            throw new IllegalArgumentException(
                    "So luong khong hop le!");
        }

        if (s.getDonGia() < 0) {
            throw new IllegalArgumentException(
                    "Don gia khong hop le!");
        }

        if (s instanceof SachThamKhao) {
            SachThamKhao stk = (SachThamKhao) s;

            if (stk.getThue() < 0) {
                throw new IllegalArgumentException(
                        "Thue khong hop le!");
            }
        }
    }

    // tim sach theo ma
    public Sach tim(String ma) {

        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(ma)) {
                return s;
            }
        }

        throw new NoSuchElementException(
                "Khong tim thay sach!");
    }

    // hien thi danh sach
    public void hienThi() {

        if (ds.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }

        for (Sach s : ds) {
            System.out.println(s);
            System.out.println("-------------------");
        }
    }

    // xoa sach
    public void xoa(String ma) {

        Sach s = tim(ma);
        ds.remove(s);

        System.out.println("Xoa thanh cong!");
    }

    // sua sach
    public void sua(String ma, Scanner sc) {

        Sach s = tim(ma);

        System.out.println("Nhap thong tin moi:");

        // luu lai ma cu de tranh thay doi ma
        s.nhap(sc);

        if (s.getMaSach() == null
                || s.getMaSach().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Ma sach khong hop le!");
        }

        kiemTraSach(s);

        System.out.println("Sua thanh cong!");
    }

    // tong tien tat ca sach
    public double tongTien() {

        double tong = 0;

        for (Sach s : ds) {
            tong += s.tinhThanhTien();
        }

        return tong;
    }

    // tong tien sach giao khoa
    public double tongTienSGK() {

        double tong = 0;

        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                tong += s.tinhThanhTien();
            }
        }

        return tong;
    }

    // tong tien sach tham khao
    public double tongTienSTK() {

        double tong = 0;

        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tong += s.tinhThanhTien();
            }
        }

        return tong;
    }

    // trung binh don gia sach tham khao
    public double trungBinhDonGiaSTK() {

        double tong = 0;
        int dem = 0;

        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }

        if (dem == 0) {
            return 0;
        }

        return tong / dem;
    }

    // xuat sach giao khoa theo nha xuat ban
    public void xuatTheoNXB(String nxb) {

        boolean timThay = false;

        for (Sach s : ds) {

            if (s instanceof SachGiaoKhoa
                    && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {

                System.out.println(s);
                timThay = true;
            }
        }

        if (!timThay) {
            System.out.println("Khong co sach phu hop!");
        }
    }

    // lay danh sach de ghi file
    public ArrayList<Sach> getDanhSach() {
        return ds;
    }

    // them danh sach khi doc file
    public void setDanhSach(ArrayList<Sach> ds) {
        this.ds = ds;
    }
}
