
import java.util.Scanner;

public class OE {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int e = 0, o = 0;

            for (int i = 0; i < 10; i++) {
                int n = sc.nextInt();
                if (n % 2 == 0) {
                    e++;
                } else {
                    o++;
                }
            }

            System.out.println("Even: " + e);
            System.out.println("Odd: " + o);
        }
    }
