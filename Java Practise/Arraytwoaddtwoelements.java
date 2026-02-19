import java.util.Scanner;
public class Arraytwoaddtwoelements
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

        
        for(int i=0;i<n;i++)
        {
            if(arr[i]<arr[n-1])
                {
                    arr[i]=arr[i]+arr[i+1];

                }            
        }
        System.out.println("Modified Array:");
        for(int i=0;i<n;i++)
        {
            System.out.print(arr[i]+" ");
            }    }
}
