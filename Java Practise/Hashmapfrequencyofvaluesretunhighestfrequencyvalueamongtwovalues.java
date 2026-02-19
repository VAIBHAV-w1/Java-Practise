import java.util.*;
public class Hashmapfrequencyofvaluesretunhighestfrequencyvalueamongtwovalues
{
    public static void main(String []args)
    {
        HashMap<Integer, Integer> hm=new HashMap<>();
        hm.put(1,10);
        hm.put(2,20);
        hm.put(3,10);
        hm.put(4,20);       
        hm.put(5,20);
        hm.put(6,10);
        hm.put(7,30);
        hm.put(8,30);
        
                    System.out.println(hm);

        if(hm!=null)
        {                int count=0;

            for(int i:hm.keySet())
            {
                int value=hm.get(i);

            if(hm.containsValue(value))
            {
                for(int j:hm.values())
                {
                    if(j==value)
                    {
                        count++;
                    }
                }
                
            }
            else
            {
                System.out.println("Value "+value+" is not present in the hashmap");
            }

        }
        if(count>1)
                {
                    System.out.println("Frequency of value  is: "+count);
                }
    }
}
}