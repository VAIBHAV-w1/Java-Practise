import java.util.*;
class ArrayListExampleplusone
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> arrlis=new ArrayList<>();
        System.out.println("enter the size of the arraylist");
        int n=sc.nextInt();
        for (int i = 0; i < n; i++) 
       {
                    arrlis.add(sc.nextInt());
       }
        System.out.println(arrlis);
        if(arrlis.size()>0)
        {
            for (int i = arrlis.size()-1; i>=0;  i--) 
            {
                if(arrlis.get(i)!=9)
                {
                    arrlis.set(i,arrlis.get(i)+1);
                    break;
                }
                else if(arrlis.get(i)==9)
                {
                    arrlis.set(i,0);
                }
                                   

            }
             if(arrlis.get(0)==0)
              { 
                arrlis.add(0,1);
              }
        }
        System.out.println(arrlis);
    }
}