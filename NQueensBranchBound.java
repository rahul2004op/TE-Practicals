public class NQueensBranchBound {
    static int N = 4; // You can change N to any value

    // Track columns, and diagonals
    static boolean[] col = new boolean[N];
    static boolean[] diag1 = new boolean[2 * N - 1]; // row + col
    static boolean[] diag2 = new boolean[2 * N - 1]; // row - col + N - 1

    static int[] board = new int[N]; // board[i] = column position of queen in row i

    public static void main(String[] args) {
        System.out.println("Solutions for " + N + "-Queens Problem:");
        solve(0);
    }

    static void solve(int row) {
        if (row == N) {
            print();
            return;
        }

        for (int i = 0; i < N; i++) {
            if (!col[i] && !diag1[row + i] && !diag2[row - i + N - 1]) {
                // Place queen
                board[row] = i;
                col[i] = diag1[row + i] = diag2[row - i + N - 1] = true;

                solve(row + 1); // Recurse to next row

                // Backtrack
                col[i] = diag1[row + i] = diag2[row - i + N - 1] = false;
            }
        }
    }

    static void print() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (board[i] == j) System.out.print("Q ");
                else System.out.print(". ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
