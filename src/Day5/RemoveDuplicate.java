package Day5;

import java.util.Scanner;

public class RemoveDuplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String : ");
        String str = sc.nextLine();
        String result = "";
        for(int i=0; i<str.length(); i++)
        {
            if (result.indexOf(str.charAt(i))==-1) {
                result = result + str.charAt(i);
            }
        }
        System.out.println(result);
    }
}
