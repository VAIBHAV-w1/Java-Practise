import java.util.Scanner;
public class PrintConsonents
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        // String str="hello";
        // String str1=new String("hello");
        String str2=sc.nextLine();
        str2=str2.toLowerCase();
        // System.out.println(str==str1);
        int c=0;
        for(int i=0;i<str2.length();i++)
        {
            char ch=str2.charAt(i);
            if(ch!='A'&& ch!='E' && ch!='I' && ch!='O' && ch!='U')
            {
                c++;
            }
        }
        System.out.println(c);
    }
}