import java.util.Scanner;
public class divisible {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int num = sc.nextInt();
        if((num%5==0) && (num%11 == 0))
        {
            System.out.println(num+" is divisible by 5 and 11");
        }
        else if(num%5 == 0 && num%11!=0)
        {
            System.out.println(num+" is divisible by 5 but not by 11");
        }
        else if(num%5!= 0 && num%11==0)
        {
            System.out.println(num+" is not divisible by 5 but divisible by 11");
        }
        else
        {
            System.out.println(num+" is not divisible by 5 and 11");
        }
    }
}
