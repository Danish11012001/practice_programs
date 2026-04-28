package Day4_HomeWork;

import java.util.Scanner;

public class TrainingDay4_FibonacciSeriesHW {
    public static void Fibonacci()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of terms : ");
        int num = sc.nextInt();
        int[] arr = new int[num];
        arr[0] = 0;
        arr[1] = 1;
        arr[2] = 1;
        for(int i = 3; i<num; i++)
        {
            arr[i] = arr[i-1] + arr[i-2];
        }
        System.out.println("Fibonacci Series :");
        for(int i=0; i<num; i++)
        {
            System.out.print(arr[i]+" ");
        }
    }

    public static void main(String[] args) {
        Fibonacci();
    }
}
