import java.util.Scanner;

public class reversenumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // a. Take user input for a number
        System.out.print("Enter a number: ");
        long number = sc.nextLong();
        long originalNumber = number;

        // b. Find the count of digits
        int count = 0;
        long tempNum = number;
        while (tempNum > 0) {
            tempNum /= 10;
            count++;
        }

        // c. Find the digits and save them in an array
        int[] digits = new int[count];
        tempNum = number;
        for (int i = 0; i < count; i++) {
            digits[i] = (int)(tempNum % 10);
            tempNum /= 10;
        }

        // d. Create an array to store elements in reverse order
        int[] reversedArray = new int[count];
        for (int i = 0; i < count; i++) {
            // Note: because we extracted digits using %, they are 
            // already "backwards" in the first array relative to the original number.
            // To truly reverse the digits array:
            reversedArray[i] = digits[count - 1 - i];
        }

        // e. Finally, display the elements of the array
        System.out.print("Digits in reverse order: ");
        for (int i = 0; i < count; i++) {
            System.out.print(digits[i] + " ");
        }
    }
}
