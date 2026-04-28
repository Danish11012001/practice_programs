import java.util.Scanner;
public class FacorialUsingAnotherFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long num = sc.nextLong();
        factorialUsingMethod obj = new factorialUsingMethod();
        long result = obj.factorial(num);
        System.out.println(result);
    }
}
