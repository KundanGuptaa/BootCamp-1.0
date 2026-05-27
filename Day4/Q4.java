import java.util.*;
public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Size of array:");
        int n = sc.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter value of " + i + 1 + " element:");
            a[i] = sc.nextInt();
        }
        int newN=1;
        for(int i=1;i<n;i++){
            if(a[i]!=a[i-1]){
                a[newN]=a[i];
                newN++;
            }
        }
        for(int i=0;i<newN;i++) System.out.print(a[i]);
    }
}
