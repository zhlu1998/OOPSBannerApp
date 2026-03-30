import java.util.Scanner;

public class trianglearea {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the base in cm: ");
        double base_cm = scanner.nextDouble();

        System.out.print("Enter the height in cm: ");
        double height_cm = scanner.nextDouble();

        // Calculate area in sq cm
        double area_sq_cm = 0.5 * base_cm * height_cm;

        // Convert area to sq inches (1 inch = 2.54 cm, so 1 sq inch = 2.54^2 sq cm)
        double area_sq_in = area_sq_cm / (2.54 * 2.54);

        // Print results
        System.out.println("The Area of the triangle in sq in is " + area_sq_in + " and sq cm is " + area_sq_cm);

        scanner.close();
    }
}
