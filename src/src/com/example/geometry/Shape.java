package com.example.geometry;
public class Shape {
    public static class Circle{
        long radius;
        public Circle(long radius){
            this.radius = radius;
        }
        public long getRadius() {
            return radius;
        }

    }
    class Rectangle{
        int breadth;
        int length;
        Rectangle(int breadth, int legnth){
            this.breadth = breadth;
            this.length = legnth;
        }
    }
}
