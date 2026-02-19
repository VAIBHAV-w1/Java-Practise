import java.util.*;
public class Stringremovespaces
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        String str2=sc.nextLine();
        for(int i=0;i<str2.length();i++)  
        {      
            if(str2.charAt(i)==' ')
            {
                System.out.print("");
            }
            else
            {
                System.out.print(str2.charAt(i));
            }
            
        }
    }
}
