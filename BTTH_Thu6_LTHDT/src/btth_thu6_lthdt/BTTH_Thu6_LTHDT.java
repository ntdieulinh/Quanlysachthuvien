/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package btth_thu6_lthdt;

/**
 *
 * @author admin
 */
import java.util.ArrayList;
import java.util.Scanner;
public class BTTH_Thu6_LTHDT {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        ArrayList<Sach> danhSachSach = new ArrayList<>();
        int chon;
        
        do{
            System.out.println("\n===== Quan Ly Sach Thu Vien =====");
            System.out.println("1. Them Sach");
            System.out.println("2. Hien thi danh sach sach");
            System.out.println("3. Tim sach theo ma sach");
            System.out.println("4. Thoat");
            System.out.print("Nhap lua chon: ");
            
            chon = Integer.parseInt(sc.nextLine());
            
            
            switch (chon) {
                case 1 -> {
                    System.out.print("Nhap ma sach: ");
                    String maSach = sc.nextLine();
                    
                    System.out.print("Nhap tieu de: ");
                    String tieuDe = sc.nextLine();
                    
                    System.out.print("Nhap tac gia: ");
                    String tacGia = sc.nextLine();
                    
                    System.out.print("Nhap nam xuat ban: ");
                    int namXuatBan;
                    namXuatBan = Integer.parseInt(sc.nextLine());
                    
                    System.out.print("Nhap so luong: ");
                    int soLuong;
                    soLuong = Integer.parseInt(sc.nextLine());
                    
                    Sach sach = new Sach(maSach, tieuDe, tacGia, namXuatBan, soLuong);
                    
                    danhSachSach.add(sach);
                    
                    System.out.println("Them sach thanh cong!");
                }
                
                case 2 -> {
                    if (danhSachSach.isEmpty()){
                        System.out.println("Danh sach sach trong!");
                    }else {  
                        for (Sach sach : danhSachSach){
                            sach.hienThiThongTin();
                        }
                    }
                }
                
                case 3 ->{
                    System.out.print("Nhap ma sach can tim: ");
                    String maCanTim = sc.nextLine();
                    
                    boolean timThay = false;
                    
                    for (Sach sach : danhSachSach) {
                        if (sach.getMaSach().equalsIgnoreCase(maCanTim)) {
                            sach.hienThiThongTin();
                            timThay = true;
                            break;
                        }
                        
                        if (!timThay) {
                        System.out.println("Khong tim thay sach!");
                        }
                    }
                }
                
                case 4 -> {
                    System.out.println("Ket thuc chuong trinh!");
                }
                
                default -> {
                    System.out.println("Lua chon khong hop le!");
                }
            }
        } while (chon != 4);
        
        sc.close();
    } 
}
