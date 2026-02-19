import java.util.Scanner;
public class Stringnumbercountsuppercaselowercasedigitssymbolswithmethods
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        // String str="hello";
        // String str1=new String("hello");
        String str2=sc.nextLine();
        // System.out.println(str==str1);
        int u=0,l=0,d=0,s=0,le=0;
        for(int i=0;i<str2.length();i++)
        {
            char ch=str2.charAt(i);
            // if(Character.isUpperCase(ch))
            //     u++;
            // else if(Character.isLowerCase(ch))
            //     l++;
            // else if(Character.isDigit(ch))
            //     d++;
            if(!Character.isLetter(ch) && !Character.isDigit(ch))
                s++;
        }
        // System.out.println("Uppercase letters are: "+u);
        // System.out.println("Lowercase letters are: "+l);
        // System.out.println("Digits are: "+d);
        // System.out.println("Letters are: "+le);
        System.out.println("Symbols are: "+s);



    }
}
