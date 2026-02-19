import java.util.Scanner;
public class Arraytwoaddtwoelementsreturnindex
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
        System.out.println("Enter the target sum elem ");
        int target=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
                if(arr[i]+arr[j]==target && i!=j)
                {
                    System.out.println("The indices are: "+i+" and "+j);
                }
        }
    }
}