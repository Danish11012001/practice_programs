package Day4;

import java.util.*;
public class TrainingDay4_SumOfElementsInArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0;i<n;i++)
        {
            int a = sc.nextInt();
            arr.add(a);
        }
        int sum = 0;
        for(int i=0;i<n;i++)
        {
            sum = sum + arr.get(i);
        }
        System.out.println("The sum of element are : "+sum);
    }
}
