package util;

public final class TriangleValidator {
    private TriangleValidator() {}

    public static void validate(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalArgumentException("Cạnh phải > 0");
        }
        if (!(a + b > c && a + c > b && b + c > a)) {
            throw new IllegalArgumentException("Ba cạnh không tạo thành tam giác hợp lệ");
        }
    }
}

