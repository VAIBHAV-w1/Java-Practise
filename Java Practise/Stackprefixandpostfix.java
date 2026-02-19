import java.util.*;
public class Stackprefixandpostfix
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        Stack<Integer> stack=new Stack<>();
        for(int i=0;i<str.length();i++)
        {
            char ch=str.charAt(i);
            if(ch>='0' && ch<='9')
            {
                stack.push(ch-'0');
            }
            else
            {
                int a=stack.pop();
                int b=stack.pop();
                switch(ch)
                {
                    case '+':
                    stack.push(b+a);
                    break;
                    case '-':
                    stack.push(b-a);
                    break;
                    case '*':
                    stack.push(b*a);
                    break;
                    case '/':
                    stack.push(b/a);
                    break;
                }
            }
        }
          System.out.println(stack.peek());
}
}