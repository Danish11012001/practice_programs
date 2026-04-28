import java.util.*;
public class calculator {
    public static int sum(int a, int b)
    {
        return a+b;
    }
    public static int diff(int a, int b)
    {
        return a-b;
    }
    public static int mul(int a, int b)
    {
        return a*b;
    }
    public static float div(int a, int b)
    {
        return a/b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true) {
            System.out.println("Enter first number : ");
            int a = sc.nextInt();
            System.out.println("Enter second number : ");
            int b = sc.nextInt();
            System.out.println("Enter the Operation : ");
            char c = sc.next().charAt(0);
            if (c == '+') {
                System.out.println("The sum is :" + sum(a, b));
            } else if (c == '-') {
                if (a > b) {
                    System.out.println("The difference is: " + diff(a, b));
                } else {
                    System.out.println("The difference is: " + diff(b, a));
                }
            } else if (c == '*') {
                System.out.println("The product is : " + mul(a, b));
            } else if (c == '/') {
                System.out.println("The division is : " + div(a, b));
            } else {
                System.out.println("Invalid Operation");
                System.exit(0);
            }
            System.out.println("Success!");
        }
    }
}
