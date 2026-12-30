/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quanlythuvien;

import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author admin
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Sach> ds = new ArrayList<>();

        System.out.println("NHAP SACH GIAO KHOA");
        SachGiaoKhoa sgk = new SachGiaoKhoa();
        sgk.nhap(sc);
        ds.add(sgk);

        System.out.println("\nNHAP SACH THAM KHAO");
        SachThamKhao stk = new SachThamKhao();
        stk.nhap(sc);
        ds.add(stk);

        System.out.println("\n===== DANH SACH SACH =====");

        double tongTien = 0;

        for (Sach s : ds) {
            System.out.println(s.toString());
            tongTien += s.tinhThanhTien();
        }

        System.out.println("\nTong tien tat ca sach: "
                + tongTien);

        sc.close();
    }   
}
