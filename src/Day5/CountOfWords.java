package Day5;

import java.util.Scanner;

public class CountOfWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String :");
        String str = sc.nextLine();
        String[] words = str.split(" ");
        int count = 0;
        for(String word : words)
        {
            System.out.println(word);
            count ++;
        }
        System.out.println("The number of words are : "+count);
    }
}
