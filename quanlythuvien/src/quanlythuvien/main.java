/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quanlythuvien;

/**
 *
 * @author admin
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Sach s = new Sach();

        // nhap thong tin sach
        s.nhap();

        // hien thi thong tin sach
        System.out.println("\n===== THONG TIN SACH =====");
        s.hienThi();
    }
    
}
