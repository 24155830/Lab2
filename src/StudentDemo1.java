import java.util.Scanner;

class Student {
    int roll;
    String name;
    double cgpa;

    Student(int r, String n, double c) {
        roll = r;
        name = n;
        cgpa = c;
    }

    void show() {
        System.out.println(roll + " | " + name + " | " + cgpa);
    }
}

public class StudentDemo1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        Student[] s = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter Roll, Name, CGPA:");
            int r = sc.nextInt();
            String nm = sc.next();
            double c = sc.nextDouble();
            s[i] = new Student(r, nm, c);
        }

        System.out.println("\nStudent Details:");
        for (int i = 0; i < n; i++) {
            s[i].show();
        }

        Student low = s[0];
        for (int i = 1; i < n; i++) {
            if (s[i].cgpa < low.cgpa) {
                low = s[i];
            }
        }

        System.out.println("\nStudent with lowest CGPA: " + low.name);
    }
}