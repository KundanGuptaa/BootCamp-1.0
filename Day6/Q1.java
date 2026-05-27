//Write a program to sort an array which consists of only 0,1and 2 without using any sorting.
package Day6;
import java.util.*;
public class Q1 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int low=0,mid=0,high=n-1;
        while(mid<=high){
            if(a[mid]==0){
                int t=a[low];
                a[low]=a[mid];
                a[mid]=t;
                low++;mid++;
            }else if(a[mid]==1){
                mid++;
            }else{
                int t=a[mid];
                a[mid]=a[high];
                a[high]=t;
                high--;
            }
        }
        for(int i=0;i<n;i++){
            System.out.print(a[i]);
        }

    }
}
