import java.util.Scanner;

public class basiccalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        double number1 = scanner.nextDouble();

        System.out.print("Enter the second number: ");
        double number2 = scanner.nextDouble();

        // Perform operations
        double addition = number1 + number2;
        double subtraction = number1 - number2;
        double multiplication = number1 * number2;
        double division = number1 / number2;

        // Print results
        System.out.println("The addition value of " + number1 + " and " + number2 + " is " + addition);
        System.out.println("The subtraction value of " + number1 + " and " + number2 + " is " + subtraction);
        System.out.println("The multiplication value of " + number1 + " and " + number2 + " is " + multiplication);
        System.out.println("The division value of " + number1 + " and " + number2 + " is " + division);

        scanner.close();
    }
}