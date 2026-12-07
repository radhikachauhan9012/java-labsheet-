import java.util.Scanner;

public class Q06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] original = new int[5];
        int[] copy = new int[5];

        System.out.println("Enter 5 integers:");
        for (int i = 0; i < original.length; i++) {
            original[i] = sc.nextInt();
            copy[i] = original[i];
        }

        System.out.println("Copied array:");
        for (int value : copy) {
            System.out.print(value + " ");
        }
        sc.close();
    }
}
