import java.util.Scanner;

public class Q5 {
    public static void reverse(int a[], int l, int r) {
        while (l < r) {
            int temp = a[l];
            a[l] = a[r];
            a[r] = temp;
            l++;
            r--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Size of array:");
        int n = sc.nextInt();
        System.out.print("Enter value of d:");
        int d = sc.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter value of " + i + 1 + " element:");
            a[i] = sc.nextInt();
        }
        d = d % n;
        reverse(a, 0, d - 1);
        reverse(a, d, n - 1);
        reverse(a, 0, n - 1);
        System.out.print("Rotated array:");
        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.print(a[i]);
        }
    }

}
