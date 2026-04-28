package Day4_HomeWork;

import java.util.Scanner;

public class TrainingDay4_SumOfEvenNumbersInArrayHW {
    public static void EvenSum()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements: ");
        for(int i=0;i<n;i++)
        {
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        for(int i=0;i<n;i++)
        {
            if(arr[i] % 2 == 0)
            {
                sum = sum + arr[i];
            }
        }
        System.out.println("Sum of even elements is : "+sum);
    }

    public static void main(String[] args) {
        EvenSum();
    }
}
