import java.util.*;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Array size:");
        int n = sc.nextInt();
        System.out.print("Array element:");
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (a[i] == a[j]) {
                    count++;
                }
            }
            if (count > n / 2) {
                System.out.print("Majority element:" + a[i]);
                return;
            }
        }
        System.out.print("No majority element");
    }

}
