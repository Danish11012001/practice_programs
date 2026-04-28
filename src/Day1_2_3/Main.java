import java.util.Scanner;

import static java.lang.System.out;

public class Main {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        while(true)
        {
        out.println("Select the operations to perform");
        out.println("1. Addition");
        out.println("2. Subtraction");
        out.println("3. Multiplication");
        out.println("4. Exit");
        int choice = sc.nextInt();
            switch (choice)
            {
                case 1:
                    out.println("Performing Addition");
                    out.println("Enter first number: ");
                    int a = sc.nextInt();
                    out.println("Enter second number: ");
                    int b = sc.nextInt();
                    out.println("Sum : "+ (a+b));
                    break;
                case 2:
                    out.println("Performing Subtraction");
                    out.println("Enter first number: ");
                    int c = sc.nextInt();
                    out.println("Enter second number: ");
                    int d = sc.nextInt();
                    if(c>d)
                        out.println("Difference : " + (c - d));
                    else
                        out.println("Difference : " + (d - c));
                    break;
                case 3:
                    out.println("Performing Multiplication");
                    out.println("Enter first number: ");
                    int e = sc.nextInt();
                    out.println("Enter second number: ");
                    int f = sc.nextInt();
                    out.println("Sum : "+ (e*f));
                    break;
                case 4:
                    out.println("Exited");
                    System.exit(0);
                    break;
                default:
                    out.println("Invalid Selection");
                    break;
            }
        }
    }
}