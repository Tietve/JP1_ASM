package model;

import util.TriangleValidator;

public class Triangle {
    private double side1;
    private double side2;
    private double side3;

    public Triangle() {
        this(0, 0, 0);
    }

    public Triangle(double side1, double side2, double side3) {
        setSides(side1, side2, side3);
    }

    public double getSide1() { return side1; }
    public double getSide2() { return side2; }
    public double getSide3() { return side3; }

    public void setSides(double side1, double side2, double side3) {
        TriangleValidator.validate(side1, side2, side3);
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    public void setSide1(double side1) { setSides(side1, this.side2, this.side3); }
    public void setSide2(double side2) { setSides(this.side1, side2, this.side3); }
    public void setSide3(double side3) { setSides(this.side1, this.side2, side3); }

    public double calculatePerimeter() {
        return side1 + side2 + side3;
    }

    public double calculateArea() {
        double s = calculatePerimeter() / 2.0;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }
}
