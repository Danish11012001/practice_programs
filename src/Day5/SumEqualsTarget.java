package Day5;

import java.util.Scanner;

public class SumEqualsTarget {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of Elements : ");
        int num = sc.nextInt();
        int[] arr = new int[num];
        System.out.println("Enter the elements : ");
        for (int i=0; i<num; i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the Target : ");
        int target = sc.nextInt();
        for(int i=0; i<num ; i++)
        {
            for(int j=i+1; j<num; j++)
            {
                if((arr[i] + arr[j]) == target)
                {
                    System.out.println(i+1);
                    System.out.println(j+1);
                }
            }
        }
    }
}
