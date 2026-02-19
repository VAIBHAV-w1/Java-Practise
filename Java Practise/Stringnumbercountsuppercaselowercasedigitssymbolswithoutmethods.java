import java.util.Scanner;
public class Stringnumbercountsuppercaselowercasedigitssymbolswithoutmethods
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        // String str="hello";
        // String str1=new String("hello");
        String str2=sc.nextLine();
        // System.out.println(str==str1);
        int u=0,l=0,d=0,s=0;
        for(int i=0;i<str2.length();i++)
        {
            char ch=str2.charAt(i);
            if(ch >= 65 && ch<=90)
                u++;
            else if(ch>=97 && ch<=122)
                l++;
            else if(ch>=48 && ch<=57)
                d++;
            else if(ch>=31 && ch<=47 )
                s++;
        }
        System.out.println("Uppercase letters are: "+u);
        System.out.println("Lowercase letters are: "+l);
        System.out.println("Digits are: "+d);
        System.out.println("Symbols are: "+s);



    }
}
