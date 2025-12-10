import java.util.Scanner;
class day {
    public static void main(String[] a) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter the day number (1-31): ");
        int d = s.nextInt();

        String w;
        if (d < 1 || d > 31) {
            w = "Invalid Day Number";
        } else {
            int i = (d - 1) % 7 + 1;

            switch (i) {
                case 1:
                    w = "Monday";
                    break;
                case 2:
                    w = "Tuesday";
                    break;
                case 3:
                    w = "Wednesday";
                    break;
                case 4:
                    w = "Thursday";
                    break;
                case 5:
                    w = "Friday";
                    break;
                case 6:
                    w = "Saturday";
                    break;
                case 7:
                    w = "Sunday";
                    break;
                default:
                    w = "Error in calculation";
                    break;
            }
        }System.out.println("The corresponding weekday is: " + w);
    }
}