package Day5;

import java.util.Scanner;

public class DuplicateCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String :");
        String s = sc.nextLine();
        int count =0;
        String result = "";
        for(int i=0; i<s.length(); i++)
        {
            char ch = s.charAt(i);
            for(int j=i+1; j<s.length(); j++)
            {
                if((s.charAt(j) == ch) && (result.indexOf(s.charAt(j))==-1))
                {
                    result = result + ch;
                    count++;
                }
            }
        }
        System.out.println("Number of repeating letters are : "+count);
        System.out.println("Letters are : ");
        for(int i=0;i<result.length();i++)
        {
            System.out.println(result.charAt(i));
        }
    }
}
