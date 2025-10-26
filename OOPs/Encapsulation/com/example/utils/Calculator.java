package OOPs.Encapsulation.com.example.utils;

import OOPs.Encapsulation.com.example.geometry.Circle;
import OOPs.Encapsulation.com.example.geometry.Rectangle;

public class Calculator {

    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(5, 10);
        Circle circle = new Circle(5.5);

        double circleArea = Math.PI * Math.pow(circle.radius, 2);
        double rectangleArea = rectangle.length * rectangle.breadth;

        System.out.printf("Area of Circle: %.2f", circleArea);
        System.out.println();
        System.out.printf("Area of Rectangle: %.2f", rectangleArea);
    }
}
