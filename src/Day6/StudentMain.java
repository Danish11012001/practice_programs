package Day6;
import java.util.Scanner;

class Student {
    int id;
    String name;
    public Student(int id, String name)
    {
        this.id = id;
        this.name = name;
    }
}

public class StudentMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        Student s1 = new Student(id,name);
        Student s2 = new Student(10,"Ankit");
        System.out.println("ID : "+s1.id);
        System.out.println("Name : "+s1.name);
        System.out.println(s2.id);
        System.out.println(s2.name);
    }
}
