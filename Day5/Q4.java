import java.util.Scanner;
public class Q4 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int curLen=1,maxLen=1;
        for(int i=1;i<n;i++){
            if((a[i]%2==0&&a[i-1]%2==0)||(a[i]%2==0&& a[i-1]%2==0)){
                curLen++;
                if(curLen>maxLen)
                    maxLen=curLen;
            }else{
                curLen=1;
            }
        }
    }
    
}
