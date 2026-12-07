import java.util.Scanner;

public class Q04_MultipleCatchBlocks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = {10, 20, 30, 40, 50};
        try {
            System.out.print("Enter first number: ");
            int a = Integer.parseInt(sc.nextLine());
            System.out.print("Enter second number: ");
            int b = Integer.parseInt(sc.nextLine());
            System.out.println("Division result: " + (a / b));

            System.out.print("Enter an array index (0-4): ");
            int index = Integer.parseInt(sc.nextLine());
            System.out.println("Array element: " + numbers[index]);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index. Enter an index from 0 to 4.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid integer values.");
        }
        sc.close();
    }
}
