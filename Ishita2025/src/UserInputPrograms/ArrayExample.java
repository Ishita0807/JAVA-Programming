public class ArrayExample {

    public static void main(String[] args) {

        // ---------- 1D Arrays ----------
        int x[] = {1, 2, 3};
        int y[] = {10, 20, 30};
        int z[] = new int[3]; // Default values {0, 0, 0}
        char ch[] = {'a', 'b', 'c'};

        // Print x array using index
        for (int index = 0; index < x.length; index++) {
            System.out.print(x[index] + " ");
        }

        System.out.println();

        // Print y array using index
        for (int index = 0; index < y.length; index++) {
            System.out.print(y[index] + " ");
        }

        System.out.println();

        // Print z array using index (default values)
        for (int index = 0; index < z.length; index++) {
            System.out.print(z[index] + " ");
        }

        System.out.println();

        // Print x array using enhanced for loop
        for (int element : x) {
            System.out.print(element + " ");
        }

        System.out.println();

        // Print char array using enhanced for loop
        for (char element : ch) {
            System.out.print(element + " ");
        }

        System.out.println();

        // ---------- 2D Array ----------
        int a[][] = {
            {1, 2, 4},
            {3, 5, 7}
        };

        System.out.println("\n2D Array:");
        for (int row = 0; row < a.length; row++) {
            for (int col = 0; col < a[row].length; col++) {
                System.out.print(a[row][col] + " ");
            }
            System.out.println();
        }

        // ---------- 3D Array ----------
        int[][] b = {
            {1, 2, 4},
            {3, 5, 7}
        };
        int[][] c = new int[2][3]; // 2 rows, 3 columns

        System.out.println("\n3D-like (2D format):");
        for (int row = 0; row < b.length; row++) {
            for (int col = 0; col < b[row].length; col++) {
                System.out.print(b[row][col] + " ");
            }
            System.out.println();
        }

        // ---------- Ragged Array ----------
        int arr[][] = {
            {1, 2, 4},
            {3, 5, 7, 8},
            {1, 8}
        };

        System.out.println("\nRagged Array:");
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                System.out.print(arr[row][col] + " ");
            }
            System.out.println();
        }
    }
}
