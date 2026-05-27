package Day5;

import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Array Size:");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.print("-1");
            return;
        }
        int a[] = new int[n];
        System.out.print("Array Element:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int totalSum = 0;
        for (int i = 0; i < n; i++) {
            totalSum += a[i];
        }
        int leftSum = 0;
        for (int i = 0; i < n; i++) {
            totalSum -= a[i];

            if (leftSum == totalSum) {
                System.out.print(i);
                return;
            }
            leftSum += a[i];
        }
        System.out.print("-1");
    }

}
