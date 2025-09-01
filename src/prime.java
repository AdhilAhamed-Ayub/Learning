import java.util.Scanner;

public class prime {

    public static void main(String[] args) {
        int c = 2;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number:");
        int num = sc.nextInt();
        while (c < num) {
            if (num % c*c == 0) {
                System.out.print("not prime");
                return;
            }
            c = c + 1;
        }
        System.out.print("is prime");
    }

}
