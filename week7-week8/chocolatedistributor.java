import java.util.Scanner;

public class chocolatedistributor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of chocolates (N): ");
        int n = sc.nextInt();
        System.out.print("Enter number of children (M): ");
        int m = sc.nextInt();

        int[] result = findRemainderAndQuotient(n, m);

        System.out.println("Each child gets: " + result[0] + " chocolates.");
        System.out.println("Remaining chocolates: " + result[1]);
    }

    public static int[] findRemainderAndQuotient(int number, int divisor) {
        return new int[]{number / divisor, number % divisor};
    }
}
