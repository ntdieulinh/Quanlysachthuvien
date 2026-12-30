/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package quanlythuvien;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.NoSuchElementException;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

/**
 *
 * @author admin
 */
public class DSSach {

    private ArrayList<Sach> ds = new ArrayList<>();

    // them sach
    public void them(Sach s) {

        if (s == null) {
            throw new IllegalArgumentException(
                    "Sach khong duoc rong!");
        }

        kiemTraSach(s);

        for (Sach x : ds) {
            if (x.getMaSach().equalsIgnoreCase(
                    s.getMaSach())) {

                throw new IllegalArgumentException(
                        "Ma sach da ton tai!");
            }
        }

        ds.add(s);
        System.out.println("Them sach thanh cong!");
    }

    // kiem tra du lieu sach
    public void kiemTraSach(Sach s) {

        if (s == null) {
            throw new IllegalArgumentException(
                    "Sach khong duoc rong!");
        }

        if (s.getMaSach() == null
                || s.getMaSach().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Ma sach khong duoc rong!");
        }

        if (s.getTenSach() == null
                || s.getTenSach().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Ten sach khong duoc rong!");
        }

        if (s.getTacGia() == null
                || s.getTacGia().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Tac gia khong duoc rong!");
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

        if (!Double.isFinite(s.getDonGia())
                || s.getDonGia() < 0) {

            throw new IllegalArgumentException(
                    "Don gia khong hop le!");
        }

        if (s instanceof SachGiaoKhoa) {

            SachGiaoKhoa sgk = (SachGiaoKhoa) s;

            if (sgk.getTinhTrang() == null
                    || (!sgk.getTinhTrang().equalsIgnoreCase("Moi")
                    && !sgk.getTinhTrang().equalsIgnoreCase("Cu"))) {

                throw new IllegalArgumentException(
                        "Tinh trang phai la Moi hoac Cu!");
            }
        }

        if (s instanceof SachThamKhao) {

            SachThamKhao stk = (SachThamKhao) s;

            if (!Double.isFinite(stk.getThue())
                    || stk.getThue() < 0) {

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
            System.out.println("--------------------");
        }
    }

    // xoa sach
    public void xoa(String ma) {

        Sach s = tim(ma);

        ds.remove(s);

        System.out.println("Xoa sach thanh cong!");
    }

    // sua sach
    public void sua(String ma, Scanner sc) {

        Sach sachCu = tim(ma);

        Sach sachMoi;

        if (sachCu instanceof SachGiaoKhoa) {
            sachMoi = new SachGiaoKhoa();
        } else {
            sachMoi = new SachThamKhao();
        }

        System.out.println("Nhap thong tin moi:");
        sachMoi.nhap(sc);

        // khong cho thay doi ma sach
        if (!sachMoi.getMaSach().equalsIgnoreCase(ma)) {

            throw new IllegalArgumentException(
                    "Khong duoc thay doi ma sach!");
        }

        kiemTraSach(sachMoi);

        // cap nhat thong tin chung
        sachCu.setTenSach(sachMoi.getTenSach());
        sachCu.setTacGia(sachMoi.getTacGia());
        sachCu.setNhaXuatBan(sachMoi.getNhaXuatBan());
        sachCu.setNamXuatBan(sachMoi.getNamXuatBan());
        sachCu.setDonGia(sachMoi.getDonGia());
        sachCu.setSoLuong(sachMoi.getSoLuong());

        // cap nhat thong tin rieng
        if (sachCu instanceof SachGiaoKhoa) {

            SachGiaoKhoa cu = (SachGiaoKhoa) sachCu;
            SachGiaoKhoa moi = (SachGiaoKhoa) sachMoi;

            cu.setTinhTrang(moi.getTinhTrang());

        } else {

            SachThamKhao cu = (SachThamKhao) sachCu;
            SachThamKhao moi = (SachThamKhao) sachMoi;

            cu.setThue(moi.getThue());
        }

        System.out.println("Sua sach thanh cong!");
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
                System.out.println("--------------------");

                timThay = true;
            }
        }

        if (!timThay) {
            System.out.println("Khong co sach phu hop!");
        }
    }

    // lay danh sach
    public ArrayList<Sach> getDanhSach() {
        return ds;
    }

    // ghi file SACH.TXT
    public void ghiFile() throws IOException {

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter("SACH.TXT"))) {

            for (Sach s : ds) {

                String dong;

                if (s instanceof SachGiaoKhoa) {

                    SachGiaoKhoa sgk = (SachGiaoKhoa) s;

                    dong = "SGK;"
                            + s.getMaSach() + ";"
                            + s.getTenSach() + ";"
                            + s.getTacGia() + ";"
                            + s.getNhaXuatBan() + ";"
                            + s.getNamXuatBan() + ";"
                            + s.getDonGia() + ";"
                            + s.getSoLuong() + ";"
                            + sgk.getTinhTrang();

                } else if (s instanceof SachThamKhao) {

                    SachThamKhao stk = (SachThamKhao) s;

                    dong = "STK;"
                            + s.getMaSach() + ";"
                            + s.getTenSach() + ";"
                            + s.getTacGia() + ";"
                            + s.getNhaXuatBan() + ";"
                            + s.getNamXuatBan() + ";"
                            + s.getDonGia() + ";"
                            + s.getSoLuong() + ";"
                            + stk.getThue();

                } else {
                    continue;
                }

                bw.write(dong);
                bw.newLine();
            }
        }

        System.out.println("Ghi file thanh cong!");
    }

    // doc file SACH.TXT
    public void docFile() throws IOException {

        ArrayList<Sach> dsMoi = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader("SACH.TXT"))) {

            String dong;
            int soDong = 0;

            while ((dong = br.readLine()) != null) {

                soDong++;

                if (dong.trim().isEmpty()) {
                    continue;
                }

                try {

                    String[] a = dong.split(";", -1);

                    if (a.length != 9) {
                        throw new IllegalArgumentException(
                                "Du lieu phai co 9 truong!");
                    }

                    String loai = a[0].trim();
                    String ma = a[1].trim();
                    String ten = a[2].trim();
                    String tacGia = a[3].trim();
                    String nxb = a[4].trim();

                    int nam = Integer.parseInt(a[5].trim());
                    double gia = Double.parseDouble(a[6].trim());
                    int sl = Integer.parseInt(a[7].trim());

                    Sach s;

                    if (loai.equalsIgnoreCase("SGK")) {

                        s = new SachGiaoKhoa(
                                ma, ten, tacGia, nxb,
                                nam, gia, sl, a[8].trim());

                    } else if (loai.equalsIgnoreCase("STK")) {

                        double thue = Double.parseDouble(
                                a[8].trim());

                        s = new SachThamKhao(
                                ma, ten, tacGia, nxb,
                                nam, gia, sl, thue);

                    } else {

                        throw new IllegalArgumentException(
                                "Loai sach khong hop le!");
                    }

                    kiemTraSach(s);

                    // Kiem tra ma sach trung trong file
                    for (Sach x : dsMoi) {

                        if (x.getMaSach().equalsIgnoreCase(
                                s.getMaSach())) {

                            throw new IllegalArgumentException(
                                    "Ma sach bi trung!");
                        }
                    }

                    dsMoi.add(s);

                } catch (RuntimeException e) {

                    throw new IllegalArgumentException(
                            "Loi tai dong " + soDong
                            + ": " + e.getMessage());
                }
            }
        }

        // chi cap nhat danh sach khi doc file thanh cong
        ds = dsMoi;

        System.out.println("Doc file thanh cong!");
        System.out.println("So sach da doc: " + ds.size());
    }
}
