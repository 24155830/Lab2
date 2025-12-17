import java.util.Scanner;

class Rectangle1 {
    double l, b;

    Rectangle1() {
        l = 0;
        b = 0;
    }

    Rectangle1(double length, double breadth) {
        l = length;
        b = breadth;
    }

    void area() {
        System.out.println("Area: " + (l * b));
    }
}

public class AreaDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Rectangle1 r1 = new Rectangle1();
        System.out.print("Default ");
        r1.area();

        System.out.print("Enter length: ");
        double len = sc.nextDouble();
        System.out.print("Enter breadth: ");
        double bre = sc.nextDouble();

        Rectangle1 r2 = new Rectangle1(len, bre);
        System.out.print("Parameterized ");
        r2.area();
    }
}