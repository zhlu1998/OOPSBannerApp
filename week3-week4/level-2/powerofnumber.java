import java.util.Scanner;

public class powerofnumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // a. Get integer input for two variables named number and power.
        System.out.print("Enter the base number: ");
        int number = scanner.nextInt();
        System.out.print("Enter the power (exponent): ");
        int power = scanner.nextInt();

        // b. Create a result variable with an initial value of 1.
        long result = 1; // Use long to prevent overflow for larger powers

        // d. Create a temp variable counter and initialize to zero. Use the while loop till _**counter == power**_.
        int counter = 0;
        while (counter < power) {
            // c. In each iteration of the loop, multiply the result by the number and assign the value to the result. Also, increment the counter.
            result *= number;
            counter++;
        }

        // d. Finally, print the result.
        System.out.println(number + " raised to the power of " + power + " is: " + result);

        scanner.close();
    }
}