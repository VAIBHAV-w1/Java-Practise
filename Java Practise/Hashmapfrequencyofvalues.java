import java.util.*;
public class Hashmapfrequencyofvalues
{
    public static void main(String []args)
    {
        HashMap<Integer, Integer> hm=new HashMap<>();
        hm.put(1,10);
        hm.put(2,20);
        hm.put(3,10);
        hm.put(4,40);       
        hm.put(5,20);
        hm.put(6,10);
                    System.out.println(hm);

        if(hm!=null)
        {
            for(int i:hm.keySet())
            {
                int value=hm.get(i);

            if(hm.containsValue(value))
            {
                int count=0;
                for(int j:hm.values())
                {
                    if(j==value)
                    {
                        count++;
                    }
                }
                System.out.println("Frequency of value "+value+" is: "+count);
            }
            else
            {
                System.out.println("Value "+value+" is not present in the hashmap");
            }

        }
    }
}
}