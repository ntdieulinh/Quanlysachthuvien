/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapshape;

/**
 *
 * @author admin
 */
public class Main {
    public static void main(String[] args) {
        
        // tao doi tuong hinh chu nhat
        Rectangle hcn = new Rectangle("Red", 10, 5);
        
        // tao doi tuong hinh tam giac
        Triangle tg = new Triangle("Blue", 8, 6);
        
        // hien thi thong tin
        System.out.println("====HINH CHU NHAT====");
        System.out.println(hcn);
        
        System.out.println("\n====HINH TAM GIAC====");
        System.out.println(tg);
    }
}
