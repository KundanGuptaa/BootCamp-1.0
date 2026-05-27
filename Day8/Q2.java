package Day8;

import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter Array:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        if (n == 1 || a[0] >= a[1]) {
            System.out.println("Peak Element:"+a[0]);
            return;
        }
        for (int i = 1; i < n - 1; i++) {
            if (a[i] >= a[i - 1] && a[i] >= a[i + 1]) {
                System.out.println("Peak Element:"+a[i]);
                return;
            }
        }
        if (a[n - 1] >= a[n - 2]) {
            System.out.println("Peak Element:"+a[n - 1]);
            return;
        }
        sc.close();

    }
}
