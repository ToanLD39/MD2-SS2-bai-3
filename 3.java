import java.util.Scanner;

public class PhanLoaiTamGiac {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a, b, c;
        
        System.out.print("Nhập cạnh a: ");
        a = scanner.nextInt();
        System.out.print("Nhập cạnh b: ");
        b = scanner.nextInt();
        System.out.print("Nhập cạnh c: ");
        c = scanner.nextInt();
        
        if (a + b <= c || a + c <= b || b + c <= a) {
            System.out.println("Ba cạnh không tạo thành tam giác.");
        } else {
            if (a == b && b == c) {
                System.out.println("Tam giác đều");
            } else if (a == b || b == c || a == c) {
                System.out.println("Tam giác cân");
            } else if (a * a + b * b == c * c || a * a + c * c == b * b || b * b + c * c == a * a) {
                System.out.println("Tam giác vuông");
            } else {
                System.out.println("Tam giác thường");
            }
        }
        
        scanner.close();
    }
}