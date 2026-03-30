import java.util.Scanner;

public class multiple {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // a. Get the input value for a variable named number. Check the number is a positive integer and less than 100.
        int number;
        do {
            System.out.print("Enter a positive integer less than 100: ");
            number = scanner.nextInt();
        } while (number <= 0 || number >= 100);

        System.out.println("Multiples of " + number + " below 100:");

        // b. Create a counter variable and assign counter = number - 1; Use a while till the counter is > 1
        int counter = number - 1;
        while (counter > 1) {
            // c. Inside the loop, check if the counter perfectly divides the number. If true, print the number and continue the loop.
            // The logic in the hint seems to be checking if the *counter* is a multiple of the *number*, which is backward.
            // Assuming the intent is to find multiples of the input *number* that are below 100, the logic should be:
            if (counter % number == 0) {
                System.out.println(counter);
            }
            counter--; // The hint implies continuing the loop, which requires decrementing the counter.
        }
        scanner.close();
    }
}
