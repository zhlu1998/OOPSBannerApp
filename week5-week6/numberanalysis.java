import java.util.Scanner;

public class numberanalysis {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // a. Define an integer array of 5 elements
        int[] numbers = new int[5];

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        // b & c. Loop through and check values
        for (int i = 0; i < numbers.length; i++) {
            int num = numbers[i];
            if (num > 0) {
                // Check for even or odd
                if (num % 2 == 0) {
                    System.out.println(num + " is positive and even");
                } else {
                    System.out.println(num + " is positive and odd");
                }
            } else if (num < 0) {
                System.out.println("negative");
            } else {
                System.out.println("zero");
            }
        }

        // d. Compare the first and last element
        int first = numbers[0];
        int last = numbers[numbers.length - 1];

        if (first == last) {
            System.out.println("First and last elements are equal");
        } else if (first > last) {
            System.out.println("First element is greater than the last");
        } else {
            System.out.println("First element is less than the last");
        }
    }
}
