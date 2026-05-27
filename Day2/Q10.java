import java.util.*;
public class Q10 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your number:");
        int num=sc.nextInt();
        int f=1;
        if(num<=1){
            f=1;
        }
        for(int i=2;i<num;i++){
            if(num%i==0){
                f=0;
                break;
            }
        }
        if(f==1){
            System.out.println("Prime.");
        }else{
            System.out.println("Not Prime.");
        }
    }
}
