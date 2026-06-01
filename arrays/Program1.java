import java.io.*;
import java.util.*;

class Program1{
    static int MAX_FREQUNCY(int arr[])
    {
        int max=0;
        int max1=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==1)
            {
                max++;
                max1=Math.max(max1,max);
            }
            else
            {
                if(arr[i]==0)
                {
                    max=0;
                }
            }
        }
        return max1;
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int [n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int n1=MAX_FREQUNCY(arr);
        System.out.println(n1);
    }
}