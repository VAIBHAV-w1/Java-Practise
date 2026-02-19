import java.util.*;
public class Stringdecodeencodedvalue
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        String str2=sc.nextLine();
        int key=sc.nextInt();
        key=key%26;
        for(int i=0;i<str2.length();i++)  
        {      
            if(str2.charAt(i)-key<97)
            {
                System.out.print((char)(str2.charAt(i)-key+26));
            }
            else
            {
                System.out.print((char)(str2.charAt(i)-key));
            }
            
        }
    }
}
