import java.util.Scanner;
public class Matrix2D
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        int i1=sc.nextInt();
        int j2=sc.nextInt();
        int[][] arr=new int[i1][j2];
        for(int i=0;i<i1;i++)
        {
            for(int j=0;j<j2;j++)
            {
                arr[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<i1;i++)
        {
            for(int j=0;j<j2;j++)
            {
            System.out.print(arr[i][j]+" ");
            }
        }
        for(int i=0;i<i1;i++)
        {
            for(int j=0;j<j2;j++)
            {
            long total=arr[i][j];
            }
        }
        System.out.println();
    }
}   