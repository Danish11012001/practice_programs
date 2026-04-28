package Day4_HomeWork;

import java.util.Scanner;

public class TrainingDay4_ElementsEqualHW {
    public static void EqualArray()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of Elements : ");
        int n = sc.nextInt();
        int[] a1 = new int[n];
        int[] a2 = new int[n];
        System.out.println("Enter elements of first array : ");
        for(int i=0;i<n;i++)
        {
            a1[i] = sc.nextInt();
        }
        System.out.println("Enter elements of second array : ");
        for(int i=0;i<n;i++)
        {
            a2[i] = sc.nextInt();
        }
        int flag = 0;
        for(int i=0;i<n;i++)
        {
            if(a1[i] !=a2[i])
            {
                flag++;
            }
        }
        if(flag>0)
            System.out.println("Arrays are not equal");
        else
            System.out.println("Arrays are equal");
    }

    public static void main(String[] args) {
        EqualArray();
    }
}
