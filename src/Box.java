import java.util.Scanner;
class Box {
    double length;
    double width;
    double height;

    Box(double l, double w, double h) {
        length = l;
        width = w;
        height = h;
    }
    double volume() {
        return length * width * height;
    }
}
class Demo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter  length : ");
        double l = scanner.nextDouble();
        System.out.print("Enter  width : ");
        double w = scanner.nextDouble();
        System.out.print("Enter  height : ");
        double h = scanner.nextDouble();
        Box myBox = new Box(l, w, h);
        double boxVolume = myBox.volume();
        System.out.println("The volume : " + boxVolume);

    }
}