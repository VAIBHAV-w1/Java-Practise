import java.util.Scanner;
public class Arrayelemwhichnotrepeatedcountxor
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        // System.out.println("Enter the elem to be searched:");
        // int elem=sc.nextInt();
        // int flag=0;
        int s=0;
        for(int i=0;i<n;i++)
        {
            s=s^arr[i];
        }
        System.out.println(s);
    }
}
