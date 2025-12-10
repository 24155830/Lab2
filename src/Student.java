import java.util.Scanner;
public class Student {
    String name;
    int roll;
    String section;
    String Branch;
    Student(String name, int roll, String section, String branch) {
        this.name = name;
        this.roll = roll;
        this.section = section;
        this.Branch = branch;
    }
    void getStudentDetails() {
        System.out.println("Name: "+name);
        System.out.println("Roll: "+roll);
        System.out.println("Section: "+section);
        System.out.println("Branch: "+Branch);
    }
}
class StudentDemo{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your name");
        String name=sc.nextLine();
        System.out.println("Enter your roll");
        int roll=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter your section");
        String section=sc.nextLine();
        System.out.println("Enter your branch");
        String branch=sc.nextLine();
        Student student=new Student(name,roll,section,branch);
        student.getStudentDetails();
    }
}