//Write a program to print transpose of a matrix.
package Day9;

import java.util.*;

public class Q4 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Size:");
            int n = sc.nextInt();
            int a[][] = new int[n][n];
            int a2[][] = new int[n][n];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    a[i][j] = sc.nextInt();
                }
            }
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    a2[j][n - 1 - i] = a[i][j];
                    System.out.println();
                }
            }
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print(a2[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}