import java.util.*;
class ArrayListExampleremoveduplicatesb
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> arrlis=new ArrayList<>();
        
        ArrayList<Integer> arrlis1=new ArrayList<>();
        HashSet<Integer> hashset=new HashSet<>();
        System.out.println("enter the size of the arraylist");
        int n=sc.nextInt();
        for (int i = 0; i < n; i++) 
       {
                    arrlis.add(sc.nextInt());
       }
        System.out.println(arrlis);
        
       for(int i=0;i<arrlis.size();i++)
       {
        if(!hashset.contains(arrlis.get(i)))
        {
            hashset.add(arrlis.get(i));
            arrlis1.add(arrlis.get(i));
        }
    }
        System.out.println(arrlis1);
    }
}