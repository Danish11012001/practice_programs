package Day4_HomeWork;

import java.util.Scanner;

public class TrainingDay4_ArmstrongHW {
    public static void armstrong()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int num = sc.nextInt();
        int a = num;
        int count = 0;
        int[] arr = new int[10];
        while(a>0)
        {
            int temp = a%10;
            a = a/10;
            arr[count] = temp;
            count ++;
        }
        int sum = 0;
        for(int i=0;i<=count;i++)
        {
            int k = arr[i];
            sum = sum + (int) Math.pow(k, count);
        }
        if(sum == num)
            System.out.println(num+" is a Armstrong Number");
        else
            System.out.println(num+" is not a Armstrong Number");
    }

    public static void main(String[] args) {
        armstrong();
    }
}
