import java.util.Scanner;

class grade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the mark: ");
        int mark = sc.nextInt();

        if (mark >= 90 && mark <= 100) {
            System.out.println("Grade: O");
        } else if (mark >= 80 && mark < 90) {
            System.out.println("Grade: E");
        } else if (mark >= 70 && mark < 80) {
            System.out.println("Grade: A");
        } else if (mark >= 60 && mark < 70) {
            System.out.println("Grade: B");
        } else if (mark >= 50 && mark < 60) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: Fail or Invalid Mark");
        }


    }
}
