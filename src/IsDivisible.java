import java.util.Scanner;

//Write a method that returns whether a is divisible by b.
//
//Your method signature should be
//
//public boolean isDivisible(int a, int b)

public static class IsDivisible {
    public boolean isDivisible(int a, int b) {
        if (b==0) {
            return false;
        }
        return a%b == 0;

    }

}
public void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    IsDivisible checker = new IsDivisible();

    System.out.print("Enter the dividend: ");
    int a = scanner.nextInt();

    System.out.print("Enter the divisor: ");
    int b = scanner.nextInt();

    if (checker.isDivisible(a, b)) {
        System.out.println(a+ " is divisible " +b);

    } else  {
        System.out.println(a+ " is not divisible by " + b);
    }
}
