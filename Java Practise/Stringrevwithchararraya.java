import java.util.*;
public class Stringrevwithchararraya
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        String str2=sc.nextLine();
        char[] charr=str2.toCharArray();
        System.out.println("string is: ");
        for(int i=0;i<charr.length;i++)
        {
            System.out.print(charr[i]);
        }
        System.out.println(" ");
        System.out.println("reversed string is: ");
        for(int i=charr.length-1;i>=0;i--)
        {
            System.out.print(charr[i]);
        }
    }
}
