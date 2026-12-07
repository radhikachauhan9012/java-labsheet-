import java.util.Scanner;

public class Q3_NumberFormatException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String input = sc.nextLine();

        try {
            int number = Integer.parseInt(input);
            System.out.println("Converted integer = " + number);
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid integer.");
        }

        sc.close();
    }
}

/*
Sample Output 1:
Enter a number: 125
Converted integer = 125

Sample Output 2:
Enter a number: hello
Error: Please enter a valid integer.
*/
