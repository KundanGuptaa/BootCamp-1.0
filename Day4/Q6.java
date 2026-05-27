import java.util.*;
public class Q6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Size of array:");
        int n = sc.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter value of " + i + 1 + " element:");
            a[i] = sc.nextInt();
        }
        int k=0;
        for(int i=0;i<n;i++){
            if(a[i]!=0){
                a[k]=a[i];
                k++;
            }
        }
        for(int i=k;i<n;i++) a[i]=0;
        for(int i=0;i<n;i++) System.out.print(a[i]);
    }
}
