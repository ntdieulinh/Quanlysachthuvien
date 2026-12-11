/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapshape;

/**
 *
 * @author admin
 */
public class Triangle extends Shape {
    private int base;
    private int height;
    
    // constructor 

    public Triangle(String color, int base, int height) {
        super(color);
        this.base = base;
        this.height = height;
    }
    
    // tinh dien tich
    @Override
    public double getArea() {
        return base * height / 2.0;
    }
    
    // hien thi thong tin
    @Override
    public String toString() {
        return super.toString()
                + ", Base: " + base 
                + ", Height: " + height
                + ", Area: " + getArea();
    }
}// end lop Triangle
