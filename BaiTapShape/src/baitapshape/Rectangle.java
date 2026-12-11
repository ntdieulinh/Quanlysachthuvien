/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapshape;

/**
 *
 * @author admin
 */
public class Rectangle extends Shape {
    private int length;
    private int width;
    
    // constructor 
    public Rectangle(String color, int length, int width) {
        super(color);
        this.length = length;
        this.width = width;
    }
    
    // tinh dien tich
    @Override
    public double getArea() {
        return length * width;
    }
    
    // hien thong tin
    @Override
    public String toString() {
        return super.toString()
                + ", Length: " + length
                + ", Width: " + width
                + ", Area: " + getArea();
    }
} // end lop rectangle
