class Calc {
    void sub(int a, int b) {
        System.out.println("Int Subtraction: " + (a - b));
    }

    void sub(double a, double b) {
        System.out.println("Double Subtraction: " + (a - b));
    }

    void sub(int a, int b, int c) {
        System.out.println("Three Ints Subtraction: " + (a - b - c));
    }
}

public class subDemo {
    public static void main(String[] args) {
        Calc obj = new Calc();

        obj.sub(50, 20);
        obj.sub(15.5, 5.2);
        obj.sub(100, 30, 10);
    }
}