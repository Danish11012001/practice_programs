package Day6;

import java.util.Scanner;

class car
{
    String model;
    String color;
    float price;
    String mileage;
    car()
    {
        model = "null";
        color = "null";
        price = 0;
        mileage = "null";
    }
    car(String model, String color, float price, String mileage)
    {
        this.model = model;
        this.color = color;
        this.price = price;
        this.mileage = mileage;
    }
    void display()
    {
        System.out.println("Model : "+model);
        System.out.println("Color : "+color);
        System.out.format("Price : %.2f\n",price);
        System.out.println("MileAge :"+mileage);
    }
}
public class CarMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Model name :");
        String model = sc.nextLine();
        System.out.println("Enter color :");
        String color = sc.nextLine();
        System.out.println("Enter price :");
        float price = sc.nextFloat();
        sc.nextLine();
        System.out.println("Enter the mileage : ");
        String mileage = sc.nextLine();
        car c1 = new car();
        car c2 = new car(model, color, price, mileage);
        c1.display();
        c2.display();
    }
}
