package Day4;

import java.util.*;
public class TrainingDay4_StringBuilder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder("Welcome! ");
        String str = sc.nextLine();
        sb.append(str);
        String s = sb.toString();
        System.out.println(s.toUpperCase());

    }
}
