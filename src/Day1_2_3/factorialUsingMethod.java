import java.util.*;
import java.lang.*;
public class factorialUsingMethod {
    public static long factorial(long a)
    {
        long fact = 1;
        for(int i=1;i<=a;i++)
        {
            fact = fact*i;
        }
        return fact;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        System.out.println(factorial(a));
    }
}
