import java.util.*;

public class leapyear {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int leap = 2024;
        System.out.println("Enter the year : ");
        int num = sc.nextInt();
        if(num>leap)
        {
            if((num-leap)%4 == 0) {
                System.out.println(num + " is a leap year");
            }
            else
            {
                System.out.println(num +" is not a leap year");
            }
        }
        else if(leap>num)
        {
            if((leap-num)%4 == 0)
            {
                System.out.println(num + " is a leap year");
            }
            else
            {
                System.out.println(num + " is not a lear year");
            }
        }
    }
}