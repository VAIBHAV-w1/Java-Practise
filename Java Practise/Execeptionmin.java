import java.util.*;
class Execeptionmin{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the numbers");
        int a = sc.nextInt();
        int b=sc.nextInt();
        try {
            int c=a/b;
            System.out.println(c);
        } catch (ArithmeticException e) {
            System.out.println("Div by 0");
        }
        catch(InputMismatchException e)
        {
            System.out.println("wrong input ");
        }
        finally{
            System.out.println("finally block executed");
        }
        System.out.println("END");
    }

}