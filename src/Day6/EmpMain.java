package Day6;

import java.security.spec.ECPoint;
import java.util.Scanner;

class Employee
{
    int empid;
    String empname;
    int salary;
    public Employee()
    {
        empid = 0;
        empname = "NULL";
        salary = 0;
    }
    public Employee(int empid, String empname, int salary)
    {
        this.empid = empid;
        this.empname = empname;
        this.salary = salary;
    }
    void display()
    {
        System.out.println("ID : "+empid);
        System.out.println("Name : "+empname);
        System.out.println("Salary : "+salary);
    }
}
public class EmpMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        int salary = sc.nextInt();
        Employee[] e = new Employee[3];
        e[0] = new Employee();
        e[1] = new Employee(id,name,salary);
        e[2] = new Employee(1,"Jasper",50000);
        for(int i=0; i<3; i++)
        {
            e[i].display();
        }
    }
}
