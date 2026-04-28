import java.util.*;
public class SumNNumbersUsingMethod {
    public static int sum(int a)
    {
        int sum = 0;
        for(int i=0;i<=a;i++)
        {
            sum = sum+i;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println("The sum of n numbers is "+sum(num));
    }
}
