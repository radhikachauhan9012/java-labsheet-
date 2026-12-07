import java.util.Scanner;

public class Q5_Finally {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int number = Integer.parseInt(sc.nextLine());
            System.out.println("You entered: " + number);
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number entered.");
        } finally {
            System.out.println("Finally block is always executed.");
            sc.close();
        }
    }
}

/*
Sample Output 1:
Enter a number: 45
You entered: 45
Finally block is always executed.

Sample Output 2:
Enter a number: abc
Error: Invalid number entered.
Finally block is always executed.
*/
