package Day4;

import java.util.Scanner;

public class TrainingDay4_OddNumbersInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of Elements : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements : ");
        for(int i=0; i<n; i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println("Odd numbers are : ");
        for(int a:arr)
        {
            if(a%2!=0)
            {
                System.out.println(a);
            }
        }
    }
}
