import java.util.Scanner;
public class Stringmethods
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        String str2=sc.nextLine();
        System.out.println(str2);
        str2=str2.toUpperCase();
        System.out.println(str2);
        str2=str2.toLowerCase();
        System.out.println(str2);
        System.out.println(str2.substring(1,4));
        System.out.println(str2);
        str2=str2.replace('l','p');
        System.out.println(str2);
        System.out.println(str2.indexOf('l'));
        System.out.println(str2);
    }
}
