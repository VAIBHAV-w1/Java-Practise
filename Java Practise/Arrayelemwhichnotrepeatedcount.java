import java.util.Scanner;
public class Arrayelemwhichnotrepeatedcount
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
        int count=0;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            if(arr[i]!=arr[j])
            {
                // System.out.println("Element"+arr[i]+"is not repeated");
                count++;
                break;
                
            }
            else
            {
                // System.out.println("Element"+arr[i]+"is repeated");
                break;

            }
        }
    }
}
