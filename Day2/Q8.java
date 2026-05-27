import java.util.Scanner;

public class Q8 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your character:");
        char ch=sc.next().charAt(0);
        if(ch>='A'&&ch<='Z'){
            System.out.println("UpperCase.");
        }
        else if(ch>='a'&&ch<='z'){
            System.out.println("LowerCase.");
        }
        else{
            System.out.println("Speacial Character.");
        }
    }
}
