import java.util.Scanner;
public class Arrayparanthesischecker
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        char[] arr=str.toCharArray();
        int top=-1;
        int flag=0;

        for(int i=0;i<str.length();i++)
        {
            if(arr[i]=='(' || arr[i]=='[' || arr[i]=='{')
            {
                top++;
                arr[top]=arr[i];

            }
            else if(top!=-1)
            {

            if(arr[top]=='(' && arr[i]==')' || arr[top]=='[' && arr[i]==']' || arr[top]=='{' && arr[i]=='}')
            {
                top--;
                flag=1;
            }
            else
            {
                System.out.println("Invalid Input");
            }
        }
        
        }
        if(flag==0)
        {
            System.out.println("Paranthesis are not balanced");
        }
        else
        {
            System.out.println("Paranthesis are balanced");
        }
    }
}
