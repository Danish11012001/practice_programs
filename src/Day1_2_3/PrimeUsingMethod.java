import java.util.*;
public class PrimeUsingMethod {
    public static boolean prime(int a)
    {
        int count = 0;
        if(a==1)
        {
            return false;
        }
        else{
            for (int i = 2; i <= a / 2; i++) {
                if (a % i == 0) {
                    count++;
                    break;
                }
            }
        }
        return count <= 0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a==1)
        {
            System.out.println(a+" is not a prime number");
        }
        else {
            if (!prime(a)) {
                System.out.println(a + " is not a prime number");
            } else {
                System.out.println(a + " is a prime number");
            }
        }
    }
}

//array in java is an object