import java.util.Scanner;
public class Arraypalindrome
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
        int i=0;
        int j=n-1;
        int flag=1;
        while(i<j)
        {
            if(arr[i]!=arr[j])
            {
                System.out.println("Not a palindrome");
                flag=0;
                break;
                
            }
            i++;
            j--;
            flag=1;
            
        }
        if(flag==1)
        {
            System.out.println("Palindrome");
        }
    }
}
