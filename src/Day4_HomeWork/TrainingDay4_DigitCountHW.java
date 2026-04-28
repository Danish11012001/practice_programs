package Day4_HomeWork;

import java.util.Scanner;

public class TrainingDay4_DigitCountHW {
    public static void digitCount()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int num = sc.nextInt();
        int count = 0;
        while(num > 0)
        {
            num = num/10;
            count ++;
        }
        System.out.println("Number of Digits in the number is "+count);
    }

    public static void main(String[] args) {
        digitCount();
    }
}
