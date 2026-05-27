//
package Day9;
import java.util.*;
public class Q6 {
    public static boolean isPalindrome(String s){
        s=s.toLowerCase();
        String rev="";
        for(int i=s.length()-1;i>=0;i--){
            rev=rev+s.charAt(i);
        }
        return s.equals(rev);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        boolean res=isPalindrome(str);
        if(res){
            
        }
    }
    
}
