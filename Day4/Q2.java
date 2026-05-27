import java.util.*;
public class Q2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Size of array:");
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
            a[i]=sc.nextInt();
        boolean asc=true,desc=true;
        for(int i=0;i<n-1;i++){
            if(a[i]>a[i+1]) asc=false;
            if(a[i]<a[i+1]) desc=false;
        }
        if(asc) System.out.print("Sorted Ascending");
        else if(desc) System.out.print("Sorted Descending");
        else System.out.print("Not Sorted");
    }
}
