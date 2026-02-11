package com.example.utils;

import com.example.geometry.Shape;

public class Calculator {
    class AreaOfCircle{
        static long Area(long radius){
            long area = (long) (3.14159 * radius * radius);
            return area;
        }
    }
    static void main(String[] args) {
        Shape shape = new Shape();
        Shape.Circle circle = new Shape.Circle(34);
        System.out.println(AreaOfCircle.Area(circle.getRadius()));
    }

}