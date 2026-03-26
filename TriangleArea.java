import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter base (in cm): ");
        double base = sc.nextDouble();

        System.out.print("Enter height (in cm): ");
        double height = sc.nextDouble();

        // Area in cm²
        double areaCm = 0.5 * base * height;

        // Convert cm² to inch²
        double areaInch = areaCm / (2.54 * 2.54);

        // Output
        System.out.println("The Area of the triangle in sq in is " + areaInch
                + " and sq cm is " + areaCm);
    }
}