package array;
//11  22  33  44  55 item = 88 pos 1
// 0   1   2   3  4

import java.util.Scanner;

public class array1
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("enter the size : ");
        int size = Integer.parseInt(obj.next());
        int arr[]=new int[size+1];
        System.out.println("enter the elements  ; ");
        for( int i=0;i<size;i++)
        {
            arr[i] = obj.nextInt();
        }
        System.out.println("enter the element to be inserted");
        int item = obj.nextInt();
        System.out.println("enter the position ; ");
        int pos = obj.nextInt();
        //11  22  33  44  55  -  item = 88 pos 1
        // 0   1   2   3   4  5
        //                 i  i+1
        // dragging -->
        for( int i=size-1 ; i >= pos; i--)
        {
            arr[i+1]=arr[i];

        }
        arr[pos]=item;
        System.out.println("after insertion");
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]);
        }

    }
}
