package Day6;

import java.util.Scanner;

class Book
{
    int bookid;
    String bookname;
    int price;
    String author;
    int quantity;
    Book()
    {
        bookid = 0;
        bookname = "Null";
        price = 0;
        author = "Null";
        quantity = 0;
    }
    Book(int bookid, String bookname, int price, String author, int quantity)
    {
        this.bookid = bookid;
        this.bookname = bookname;
        this.price = price;
        this.author = author;
        this.quantity = quantity;
    }
    void display()
    {
        System.out.println("Id : "+bookid);
        System.out.println("Name : "+bookname);
        System.out.println("Price : "+price);
        System.out.println("Author : "+author);
        System.out.println("Quantity : "+quantity);
    }
}
public class BookMain {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter book id : ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter book name : ");
        String name = sc.nextLine();
        System.out.println("Enter the price : ");
        int price = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the author : ");
        String author = sc.nextLine();
        System.out.println("Enter the quantity : ");
        int quantity = sc.nextInt();
        Book b1 = new Book();
        Book b2 = new Book(id, name, price, author, quantity);
        b1.display();
        b2.display();
    }
}
