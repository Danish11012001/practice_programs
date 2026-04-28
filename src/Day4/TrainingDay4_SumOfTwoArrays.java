package Day4;

import java.util.*;
public class TrainingDay4_SumOfTwoArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements :");
        int n = sc.nextInt();
        int[] a1 = new int[n];
        System.out.println("Enter elements of first array :");
        for(int i=0; i<n; i++)
        {
            a1[i] = sc.nextInt();
        }
        System.out.println("Enter elements of second array :");
        int[] a2 = new int[n];
        for(int i = 0; i<n; i++)
        {
            a2[i] = sc.nextInt();
        }
        int[] a3 = new int[n];
        for(int i=0; i<n; i++)
        {
            a3[i] = a1[i] + a2[i];
        }
        System.out.println("Elements of array after addition :");
        for(int a : a3)
        {
            System.out.println(a);
        }
    }
}
