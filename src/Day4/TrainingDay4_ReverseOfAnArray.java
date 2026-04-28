package Day4;

import java.util.*;
public class TrainingDay4_ReverseOfAnArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements :");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements :");
        for(int i=0; i<n; i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println("Reverse order of elements :");
        for(int i=n-1;i>=0;i--)
        {
            System.out.println(arr[i]);
        }
    }
}
