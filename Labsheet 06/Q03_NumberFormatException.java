import java.util.Scanner;

public class Q03_NumberFormatException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number as a string: ");
        String value = sc.nextLine();
        try {
            int number = Integer.parseInt(value);
            System.out.println("Converted integer: " + number);
        } catch (NumberFormatException e) {
            System.out.println("Error: The entered string is not a valid integer.");
        }
        sc.close();
    }
}
