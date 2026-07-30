class MatrixFunctions {

    // Read matrix
    static void read(int[][] m, int r, int c, java.util.Scanner sc) {
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                m[i][j] = sc.nextInt();
            }
        }
    }

    // Add two matrices
    static void add(int[][] a, int[][] b, int[][] res, int r, int c) {
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                res[i][j] = a[i][j] + b[i][j];
            }
        }
    }

    // Display matrix
    static void display(int[][] m, int r, int c) {
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Check symmetric matrix
    static boolean isSymmetric(int[][] m, int r, int c) {

        if (r != c) {
            return false;
        }

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (m[i][j] != m[j][i]) {
                    return false;
                }
            }
        }
        return true;
    }
}