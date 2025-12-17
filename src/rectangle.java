import java.util.Scanner;
class Rectangle {
    double l;
    double b;
    Rectangle(double length, double breadth) {
        l = length;
        b = breadth;
    }
    void calculate() {
        double area = l * b;
        double perimeter = 2 * (l + b);
        display(area, perimeter);
    }
    void display(double area, double perimeter) {
        System.out.println("Area : " + area);
        System.out.println("Perimeter : " + perimeter);
    }
}
class RectangleDemo {
    public static void read(Scanner s) {
        System.out.print("Enter the length : ");
        double length = s.nextDouble();
        System.out.print("Enter the breadth : ");
        double breadth = s.nextDouble();
        Rectangle r = new Rectangle(length, breadth);
        r.calculate();
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        read(scanner);
        scanner.close();
    }
}