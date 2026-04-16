import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // a. Get integer input and define results array
        System.out.print("Enter a number to see its multiplication table: ");
        int num = input.nextInt();
        int[] results = new int[10];

        // b. Run a loop from 1 to 10 and store results
        for (int i = 0; i < 10; i++) {
            results[i] = num * (i + 1);
        }

        // c. Display the result from the array
        for (int i = 0; i < 10; i++) {
            System.out.println(num + " * " + (i + 1) + " = " + results[i]);
        }
    }
}
