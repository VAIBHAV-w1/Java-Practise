import java.util.*;
public class HashmapKeyfirst
{
    public static void main(String []args)
    {
        //hashmap is a collection which stores data in key and value pair
        HashMap<Integer, Integer> hm=new HashMap<>();
        //to add data in hashmap
        hm.put(1,10);
        hm.put(2,20);
        //prints all the key and value pair in the hashmap
        System.out.println(hm);
        //to get the value of a particular key
        System.out.println(hm.get(1));
        //to remove a key and its value from the hashmap
        hm.remove(2);
        System.out.println(hm);
        hm.put(3,30);
        hm.put(4,40);       
        hm.put(5,50);
        hm.put(6,60);
        System.out.println(hm);
        //to check if a particular key is present in the hashmap or not
        System.out.println(hm.containsKey(3));
        //to check if a particular value is present in the hashmap or not
        System.out.println(hm.containsValue(40));
}
}