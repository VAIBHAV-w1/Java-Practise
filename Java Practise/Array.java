import java.util.Scanner;
public class Array
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt
            ();
        }
        for(int i=0;i<n;i++)
        {
            System.out.print(arr[i]+" ");
        }
        int s=0;
        for(int i=0;i<n;i++)
        {
            s=s+arr[i];
        }
        System.out.println(s);
        int ev=0;
        int[] even=new int[n];
        int od=0;
        int[] odd=new int[n];
        for(int i=0;i<n;i++)
        {
            if(arr[i]%2==0)
            {
                ev++;
                even=arr[i];
                
            }
            else if(arr[i]%2!=0)
            {
                od++;
            }
            else
            {
                System.out.println("Not a number");
            }
        }
                    System.out.println("Even sum:"+ev);
            System.out.println("Odd sum:"+od);
    }
}