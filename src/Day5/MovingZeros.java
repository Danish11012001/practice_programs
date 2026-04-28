package Day5;

import java.util.Scanner;

public class MovingZeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of Elements : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements : ");
        for(int i=0; i<n;i++)
        {
            arr[i] = sc.nextInt();
        }
        int start = 0;
        int end = n-1;
        int[] narr = new int[n];
        for(int i=0; i<n; i++)
        {
            if(arr[i] == 0)
            {
                narr[end] = arr[i];
                end = end -1;
            }
            else
            {
                narr[start] = arr[i];
                start++;
            }
        }
        System.out.println("After zeros at the end : ");
        for(int i=0; i<n; i++)
        {
            System.out.print(narr[i]+" ");
        }
    }
}
