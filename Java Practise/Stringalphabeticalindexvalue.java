import java.util.*;
public class Stringalphabeticalindexvalue
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        String str2=sc.nextLine();
        for(int i=0;i<str2.length();i++)  
        {      
            int ascii=str2.charAt(i)-96;
            System.out.print(ascii+" ");
        }

    }
}
