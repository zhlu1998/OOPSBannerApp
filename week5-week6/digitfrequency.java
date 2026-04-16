import java.util.Scanner;

public class digitfrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // a. Take the input for a number
        System.out.print("Enter a number: ");
        String input = sc.next(); 

        // b. Find the count of digits in the number
        int count = input.length();

        // c. Find the digits in the number and save them in an array
        int[] digits = new int[count];
        for (int i = 0; i < count; i++) {
            // Convert character digit to integer
            digits[i] = Character.getNumericValue(input.charAt(i));
        }

        // d. Define a frequency array of size 10 and increase frequency
        int[] frequency = new int[10]; 
        for (int i = 0; i < digits.length; i++) {
            int digitValue = digits[i];
            frequency[digitValue]++; 
        }

        // e. Display the frequency of each digit
        System.out.println("Digit frequencies in the number:");
        for (int i = 0; i < 10; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + " appears " + frequency[i] + " time(s)");
            }
        }

        sc.close();
    }
}
