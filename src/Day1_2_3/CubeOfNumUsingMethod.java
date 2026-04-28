import java.util.*;
public class CubeOfNumUsingMethod {
    public static int cube(int a)
    {
        return a*a*a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println("The Square is "+cube(a));
    }
}
