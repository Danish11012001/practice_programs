import java.util.*;
public class SquareOfNumUsingMethod {
    public static int square(int a)
    {
        return a*a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println("The Square is "+square(a));
    }
}
