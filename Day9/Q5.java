//Write a program to perform spiral triversal of a matrix.
package Day9;

import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Row:");
        System.out.print("Col:");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int a[][] = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        int top = 0, bottom = r - 1;
        int left = 0, right = c - 1;
        while ((top <= bottom && left <= right)) {
            {
                for (int j = left; j <= right; j++) {
                    System.out.print(a[top][j]);
                    top++;
                }
                for (int i = top; i <= bottom; i++) {
                    System.out.print(a[i][right]);
                    right--;
                }
                if (top <= bottom) {
                    for (int j = right; j >= left; j--) {
                        System.out.print(a[bottom][j]);
                        bottom--;
                    }
                }
                if (left <= right) {
                    for (int i = bottom; i >= top; i--) {
                        System.out.print(a[i][left]);
                        left++;
                    }
                }
            }

        }
    }

}
