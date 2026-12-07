import java.util.Scanner;

public class Q1_ArithmeticException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        try {
            int result = a / b;
            System.out.println("Result = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        }

        sc.close();
    }
}

/*
Sample Output 1:
Enter first number: 20
Enter second number: 4
Result = 5

Sample Output 2:
Enter first number: 20
Enter second number: 0
Error: Cannot divide by zero.
*/
