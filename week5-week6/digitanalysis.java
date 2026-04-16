import java.util.Scanner;

public class digitanalysis {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // a. Create a number variable and Take user input.
        System.out.print("Enter a number: ");
        long number = scanner.nextLong();

        // b. Define an array to store the digits. Set size to maxDigit (10).
        int maxDigit = 10;
        int[] digitArray = new int[maxDigit];

        // c. Create an integer variable index with the value 0.
        int index = 0;

        // d. Use a loop to iterate until the number is not equal to 0.
        while (number != 0) {
            // e. Remove the last digit from the number and add it to the array.
            int lastDigit = (int) (number % 10);
            digitArray[index] = lastDigit;

            // f. Increment index and break if index equals maxDigit.
            index++;
            if (index == maxDigit) {
                break;
            }

            number = number / 10; // Prepare for next iteration
        }

        // g. Define variables to store largest and second largest and initialize to zero.
        int largest = 0;
        int secondLargest = 0;

        // h. Loop through the array to find the largest and second largest.
        // We only loop through the elements actually filled (up to 'index').
        for (int i = 0; i < index; i++) {
            if (digitArray[i] > largest) {
                // Before updating largest, move the current largest to secondLargest
                secondLargest = largest;
                largest = digitArray[i];
            } else if (digitArray[i] > secondLargest && digitArray[i] != largest) {
                // Update secondLargest if the digit is smaller than largest but bigger than current second
                secondLargest = digitArray[i];
            }
        }

        // i. Finally display the largest and second-largest number.
        System.out.println("Largest digit: " + largest);
        System.out.println("Second largest digit: " + secondLargest);

        scanner.close();
    }
}