public class Q19 {
    public static void main(String[] args) {
        int[][] a = new int[3][];

        a[0] = new int[] {10, 20};
        a[1] = new int[] {30, 40, 50};
        a[2] = new int[] {60, 70, 80, 90};

        System.out.println("Jagged array:");
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}
