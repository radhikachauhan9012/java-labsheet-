import java.util.Scanner;

public class Q4_MultipleCatch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");
            int number = Integer.parseInt(sc.nextLine());

            System.out.print("Enter divisor: ");
            int divisor = Integer.parseInt(sc.nextLine());

            int result = number / divisor;
            System.out.println("Result = " + result);
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid integer input.");
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        } catch (Exception e) {
            System.out.println("Error: An unexpected problem occurred.");
        }

        sc.close();
    }
}

/*
Sample Output 1:
Enter an integer: 20
Enter divisor: 5
Result = 4

Sample Output 2:
Enter an integer: abc
Error: Invalid integer input.

Sample Output 3:
Enter an integer: 20
Enter divisor: 0
Error: Division by zero is not allowed.
*/
