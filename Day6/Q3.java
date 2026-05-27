package Day6;
import java.util.*;
public class Q3 {
    public static void sort(int a[],int n){
        for(int i=0;i<n-1;i++){
            for(int j=i-1;i<n;j++){
                int t=a[i];
                a[i]=a[j];
                a[j]=t;
            }
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int sum;
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        sort(a,n);
        int l=0,r=n-1;
        while(l<r){
            if(a[l]+a[r]==sum){
                System.out.print("(%d,%d)\n",a[l],a[r]);
                l++;
                r--;
            }
        }
    }
}
