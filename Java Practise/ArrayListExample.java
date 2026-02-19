import java.util.*;
class ArrayListExample
{
    public static void main(String[] args)
    {
        ArrayList<Integer> arrlis=new ArrayList<>();
        arrlis.add(10);
        arrlis.add(20);
        arrlis.add(30);
        System.out.println(arrlis);
        System.out.println(arrlis.get(0));//prints value at the 0 index
        arrlis.add(40);
        arrlis.add(50);
        System.out.println(arrlis);
        arrlis.set(1,200);
        System.out.println(arrlis);
        arrlis.add(1,2000);//parameterised overloading we have 2 parameters
        System.out.println(arrlis);
        arrlis.remove(2);
        System.out.println(arrlis);
        arrlis.remove(Integer.valueOf(30));//will remove the first occurrence of 30 by creating the object refernce of integer 30 & Type of parameter is object if the item or value is not present in the arraylist then it will just print the same arraylist without any error
        System.out.println(arrlis);
        Collections.sort(arrlis);//will sort the array in ascending order
        System.out.println(arrlis);
        Collections.sort(arrlis,Collections.reverseOrder());//will sort the array in descending order
        System.out.println(arrlis);
        //add new element from user input at last of the arraylist
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number to add in the arraylist");
        int num=sc.nextInt();
        arrlis.add(num);
        System.out.println(arrlis);
        arrlis.sort((a,b)->a-b);//lambda func to sort the array in ascending order
        System.out.println(arrlis);
        System.out.println(arrlis.contains(3));
        
    }
}