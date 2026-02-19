import java.util.*;
public class Stackprefixandpostfixkoushik__
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        Stack<Integer> stack=new Stack<>();
        String[] arr=str.split(",");
        for(int i=0;i<arr.length;i++)
        {
           if(Character.isDigit(arr[i].charAt(0)))
                stack.push(Integer.parseInt(arr[i]));
            else
            {
                int a=stack.pop();
                int b=stack.pop();
                if(arr[i].equals("+"))
                    stack.push(b+a);
                else if(arr[i].equals("-"))
                    stack.push(b-a);
                else if(arr[i].equals("*"))
                    stack.push(b*a);
                else 
                    stack.push(b/a);
            }
        }
            System.out.println(stack.peek());
        
}
}