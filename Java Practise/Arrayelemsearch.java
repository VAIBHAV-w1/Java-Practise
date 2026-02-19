import java.util.Scanner;
public class Arrayelemsearch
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
        System.out.println("Enter the elem to be searched:");
        int elem=sc.nextInt();
        int flag=0;
        int count=0;
        for(int i=0;i<n;i++)
        {
            if(arr[i]==elem)
            {
                System.out.println("ELement Found at Index:"+i);
                flag=1;
                count++;
                break;
            }
        }

        if(flag==0)
        {
            System.out.println("Element not found in the array");
        }
        System.out.println("Repeated no of times:"+count);


    }
}
