import java.util.Scanner;
public class Arrayrotationawithreverse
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
        System.out.println("Enter the number of rotations:");
        int k=sc.nextInt();
        k=k%n;

        reverse(arr,0,k-1);
        reverse(arr,k,n-1);
        reverse(arr,0,n-1);
                for(int i=0;i<n;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
        static void reverse(int[] arr,int start,int end)
    {
            int temp=0;                    
            int i=start;
            int j=end;
            
            while(i<j)
            {
                temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
                j--;
                i++;
            }
        
      
    }

    
    }