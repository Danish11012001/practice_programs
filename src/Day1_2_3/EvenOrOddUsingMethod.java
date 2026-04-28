import java.util.*;
public class EvenOrOddUsingMethod {
    public static boolean even(int a)
    {
        if(a%2==0)
        {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(!even(a))
        {
            System.out.println("Odd");
        }
        else
        {
            System.out.println("Even");
        }
    }
}
