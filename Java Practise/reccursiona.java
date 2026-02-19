public class reccursiona
{
    boolean is_prime(int n)
    {
        int c=0;
            for(int i=2;i<Math.sqrt(n);i++)//n =O(n) and n/2 = O(n) and sqrt(n) = O(sqrt(n))
            {
                if(n%i==0)
                {
                    c++;
                    return false;
                }
            }
        
        return true;  
     }
    public static void main(String []args)
    {
        reccursiona we=new reccursiona();
        boolean arr=we.is_prime(7);        
        System.out.println(arr);

    }
}
