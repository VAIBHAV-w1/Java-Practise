//palindrome using 2 pointer approach without using a char array and withour another string
import java.util.*;
public class Stringpalindrome
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        String str2=sc.nextLine();
        int i=0;
        int j=str2.length()-1;
        int pal=1;
        while(i<j)
        {
            if(str2.charAt(i)!=str2.charAt(j))
            {
                System.out.println("not a palindrome");
                pal=0;
                return;
            }
            i++;j--;
            
        }
        if(pal==1)
        {
            System.out.println("palindrome");
        }
    }
}
