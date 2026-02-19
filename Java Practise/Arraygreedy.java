import java.util.Scanner;
public class Arraygreedy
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
                    System.err.println("");
        for(int i=0;i<n;i++)
        {
            System.out.print(arr[i]+" ");
        }
        int[] s=new int[n];
                    System.err.println("");
        for(int i=arr.length-1;i>=0;i--)
        {
            s[i]=arr[i];
            System.out.print(s[i]+" ");

                    }
                    for(int i=0;i<n;i++)
                    {
                        int[] sum=new int[n];
                        sum[i]=arr[i]+s[i];
                        System.out.println("");
                        System.out.print(sum[i]+" ");
                    }
    }
}
