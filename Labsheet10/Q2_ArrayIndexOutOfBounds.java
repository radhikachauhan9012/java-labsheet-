import java.util.Scanner;

public class Q2_ArrayIndexOutOfBounds {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.print("Enter an array index (0-4): ");
        int index = sc.nextInt();

        try {
            System.out.println("Element = " + numbers[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Index is outside the valid array range.");
        }

        sc.close();
    }
}

/*
Sample Output 1:
Enter an array index (0-4): 2
Element = 30

Sample Output 2:
Enter an array index (0-4): 8
Error: Index is outside the valid array range.
*/
