package factorial;
import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {
        System.out.print("What number would tou like to compute the factorial for? ");
        int num = scanner.nextInt();

        int factorial = 1;

        for (int i = num; i >= 1; i--) {
            factorial *= i;

            System.out.print(factorial);
        }
    }
}