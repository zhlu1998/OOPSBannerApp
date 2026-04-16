import java.util.Scanner;

public class votingcheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // a. Define an array of 10 integer elements
        int[] ages = new int[10];

        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age for student " + (i + 1) + ": ");
            ages[i] = input.nextInt();
        }

        // b. Loop through the array using the length property
        for (int i = 0; i < ages.length; i++) {
            int currentAge = ages[i];

            if (currentAge < 0) {
                System.out.println("invalid age");
            } else if (currentAge >= 18) {
                System.out.println("The student with the age " + currentAge + " can vote.");
            } else {
                System.out.println("The student with the age " + currentAge + " cannot vote.");
            }
        }
    }
}
