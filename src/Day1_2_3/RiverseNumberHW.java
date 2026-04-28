import java.util.Scanner;
public class RiverseNumberHW {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int num = sc.nextInt();
        int res = 0;
        while(num>0)
        {
            int temp = num%10;
            num = num/10;
            res = res*10 + temp;
        }
        System.out.println("Reversed :");
        System.out.println(res);
    }
}
