import java.util.*;
public class Stringrevwithchararrayb
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        String str2=sc.nextLine();
        char[] charr=str2.toCharArray();
        int i=0,j=str2.length()-1;
        while(i<j)
        {
            char temp=charr[i];
            charr[i]=charr[j];
            charr[j]=temp;
            i++;
            j--;
        }
        String str3=new String(charr);
        System.out.println(str3);
        System.out.println(Arrays.toString(charr));
    }
}
