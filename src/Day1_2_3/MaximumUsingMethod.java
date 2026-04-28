import java.util.*;
public class MaximumUsingMethod {
    public static boolean max(int a, int b)
    {
        if(a>b)
        {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if(!max(a,b))
        {
            System.out.println("The Maximum is "+b);
        }
        else {
            System.out.println("The Maximum is " + a);
        }
    }
}
