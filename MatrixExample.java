import java.util.*;
public class MatrixExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] x = new int[2][2];

        // Read elements
        for (int r = 0; r <= 1; r++) {
            for (int c = 0; c <= 1; c++) {
                System.out.print("Enter element: ");
                x[r][c] = sc.nextInt();
            }
        }

        // Print elements
        System.out.println("Matrix:");
        for (int r = 0; r <= 1; r++) {
            for (int c = 0; c <= 1; c++) {
                System.out.print(x[r][c] + " ");
            }
            System.out.println();
        }
    }
}
