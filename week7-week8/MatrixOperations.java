 import java.util.Arrays;
import java.util.Random;

public class MatrixOperations {

    // a. Method to create a random matrix taking rows and columns as parameters
    public static int[][] createRandomMatrix(int rows, int cols) {
        Random rand = new Random();
        int[][] matrix = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = rand.nextInt(10); // Random numbers 0-9
            }
        }
        return matrix;
    }

    // b. Method to find the transpose of a matrix
    public static int[][] findTranspose(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] transpose = new int[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }
        return transpose;
    }

    // g. Method to display a matrix
    public static void displayMatrix(int[][] matrix, String title) {
        System.out.println("\n" + title + ":");
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }

    // Overload for double matrices (useful for Inverse)
    public static void displayMatrix(double[][] matrix, String title) {
        System.out.println("\n" + title + ":");
        for (double[] row : matrix) {
            System.out.print("[");
            for (int i = 0; i < row.length; i++) {
                System.out.printf("%.3f%s", row[i], (i == row.length - 1 ? "" : ", "));
            }
            System.out.println("]");
        }
    }

    // c. Method to find the determinant of a 2x2 matrix
    public static int determinant2x2(int[][] m) {
        return (m[0][0] * m[1][1]) - (m[0][1] * m[1][0]);
    }

    // d. Method to find the determinant of a 3x3 matrix
    public static int determinant3x3(int[][] m) {
        int a = m[0][0], b = m[0][1], c = m[0][2];
        int d = m[1][0], e = m[1][1], f = m[1][2];
        int g = m[2][0], h = m[2][1], i = m[2][2];

        return a * (e * i - f * h) - b * (d * i - f * g) + c * (d * h - e * g);
    }

    // e. Method to find the inverse of a 2x2 matrix
    public static double[][] inverse2x2(int[][] m) {
        int det = determinant2x2(m);
        if (det == 0) return null;

        double[][] inv = new double[2][2];
        inv[0][0] = (double) m[1][1] / det;
        inv[0][1] = (double) -m[0][1] / det;
        inv[1][0] = (double) -m[1][0] / det;
        inv[1][1] = (double) m[0][0] / det;
        return inv;
    }

    // f. Method to find the inverse of a 3x3 matrix
    public static double[][] inverse3x3(int[][] m) {
        int det = determinant3x3(m);
        if (det == 0) return null;

        double[][] inv = new double[3][3];
        // Calculate the Adjugate matrix (Transpose of Cofactor matrix)
        inv[0][0] = (m[1][1] * m[2][2] - m[1][2] * m[2][1]);
        inv[0][1] = -(m[0][1] * m[2][2] - m[0][2] * m[2][1]);
        inv[0][2] = (m[0][1] * m[1][2] - m[0][2] * m[1][1]);

        inv[1][0] = -(m[1][0] * m[2][2] - m[1][2] * m[2][0]);
        inv[1][1] = (m[0][0] * m[2][2] - m[0][2] * m[2][0]);
        inv[1][2] = -(m[0][0] * m[1][2] - m[0][2] * m[1][0]);

        inv[2][0] = (m[1][0] * m[2][1] - m[1][1] * m[2][0]);
        inv[2][1] = -(m[0][0] * m[2][1] - m[0][1] * m[2][0]);
        inv[2][2] = (m[0][0] * m[1][1] - m[0][1] * m[1][0]);

        // Divide each element by determinant
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                inv[i][j] /= det;
            }
        }
        return inv;
    }

    public static void main(String[] args) {
        // Example with a 3x3 matrix
        int[][] myMatrix = createRandomMatrix(3, 3);
        displayMatrix(myMatrix, "Original Random 3x3 Matrix");

        int[][] trans = findTranspose(myMatrix);
        displayMatrix(trans, "Transpose of Matrix");

        int det = determinant3x3(myMatrix);
        System.out.println("\nDeterminant: " + det);

        if (det != 0) {
            double[][] inv = inverse3x3(myMatrix);
            displayMatrix(inv, "Inverse of Matrix");
        } else {
            System.out.println("Inverse does not exist (Determinant is 0)");
        }
    }
}
