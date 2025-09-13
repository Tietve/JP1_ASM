

import model.Triangle;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Nhập cạnh 1: ");
            double a = sc.nextDouble();
            System.out.print("Nhập cạnh 2: ");
            double b = sc.nextDouble();
            System.out.print("Nhập cạnh 3: ");
            double c = sc.nextDouble();

            Triangle tri = new Triangle(a, b, c);

            System.out.printf("Chu vi: %.4f%n", tri.calculatePerimeter());
            System.out.printf("Diện tích: %.4f%n", tri.calculateArea());
        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }
}
