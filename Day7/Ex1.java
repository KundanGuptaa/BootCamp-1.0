//Rearrange array so that postivee and negative numbers appears alternatively.
// If one type finishes early remaining elements stay at end.
package Day7;
import java.util.*;
public class Ex1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        int[] pos=new int[n];
        int[] neg=new int[n];
        int p=0,q=0;
        for(int i=0;i<n;i++){
          a[i]=sc.nextInt()  ;
          if(a[i]>=0){
            pos[p++]=a[i];
          }else{
            neg[q++]=a[i];
          }
        }
        int i=0,j=0,k=0;
        while(i<p&&j<q){
            a[k++]=pos[i++];
        }
        while(j<q){
            a[k++]=neg[j++];
        }
        for(int x=0;i<n;x++){
            System.out.print(a[i]+" ");
        }

    }
}
