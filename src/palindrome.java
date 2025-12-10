import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        int a;
        System.out.println("Enter the number\n");
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        int n=a; int temp=0; int sum=0;
        while(n>0) {
          temp=n%10;
          sum=(sum*10)+temp;
          n=n/10;
        }
        if(sum==a) {System.out.println("Palindrome");}
        else {System.out.println("Not Palindrome");}

    }
}
