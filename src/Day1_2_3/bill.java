import java.util.*;
public class bill {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the units used :");
        int unit = sc.nextInt();
        int bill = 0;
        if(unit<=100)
        {
            bill = unit*9;
        }
        else if(unit <=300 && unit>100)
        {
            bill = 100*9 + (unit - 100)*11;
        }
        else if(unit>300)
        {
            bill = 100*9 + 200*11 + (unit-300)*13;
        }
        System.out.println("The bill is : "+bill);
    }
}
