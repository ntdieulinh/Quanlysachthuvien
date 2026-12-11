/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapshape;

/**
 *
 * @author admin
 */
public abstract class Shape {
    public String color;

    // constructor 
    public Shape(String color) {
        this.color = color;
    }

    //getter
    public String getColor() {
        return color;
    }

    // setter
    public void setColor(String color) {
        this.color = color;
    }
    
    // phuong thuc truu tuong
    public abstract double getArea();

    // phuong thuc toString 
    @Override
    public String toString() {
        return "Color: " + color; 
    } 
}// end lop shape
