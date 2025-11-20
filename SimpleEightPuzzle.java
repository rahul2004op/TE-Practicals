import java.util.*;

public class SimpleEightPuzzle {

    static int g = 0; // Number of moves

    static void print(int[] puzzle) {
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0) System.out.println();
            System.out.print((puzzle[i] == -1 ? "_ " : puzzle[i] + " "));
        }
        System.out.println("\n");
    }

    static void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    static int heuristic(int[] current, int[] goal) {
        int h = 0;
        for (int i = 0; i < 9; i++) {
            if (current[i] == -1) continue;
            for (int j = 0; j < 9; j++) {
                if (current[i] == goal[j]) {
                    h += Math.abs(i / 3 - j / 3) + Math.abs(i % 3 - j % 3);
                }
            }
        }
        return h + g;
    }

    static void moveBest(int[] current, int[] goal) {
        int blank = 0;
        for (int i = 0; i < 9; i++){
            if (current[i] == -1) blank = i;
        }

        int[][] directions = {
            {0, -1}, {0, 1}, {-1, 0}, {1, 0}
        };

        int bestHeuristic = Integer.MAX_VALUE;
        int[] bestMove = Arrays.copyOf(current, 9);

        for (int[] dir : directions) {
            int r = blank / 3 + dir[0];
            int c = blank % 3 + dir[1];
            if (r >= 0 && r < 3 && c >= 0 && c < 3) {
                int newPos = r * 3 + c;
                int[] temp = Arrays.copyOf(current, 9);
                swap(temp, blank, newPos);
                int h = heuristic(temp, goal);
                if (h < bestHeuristic) {
                    bestHeuristic = h;
                    bestMove = temp;
                }
            }
        }

        System.arraycopy(bestMove, 0, current, 0, 9);
    }

    static boolean isSolved(int[] current, int[] goal) {
        return Arrays.equals(current, goal);
    }

    static boolean isSolvable(int[] start) {
        int inv = 0;
        for (int i = 0; i < 9; i++) {
            if (start[i] == -1) continue;
            for (int j = i + 1; j < 9; j++) {
                if (start[j] != -1 && start[i] > start[j]) inv++;
            }
        }
        return inv % 2 == 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] start = new int[9];
        int[] goal = new int[9];

        System.out.println("Enter start state (use -1 for blank):");
        for (int i = 0; i < 9; i++) start[i] = sc.nextInt();

        System.out.println("Enter goal state (use -1 for blank):");
        for (int i = 0; i < 9; i++) goal[i] = sc.nextInt();

        print(start);

        if (!isSolvable(start)) {
            System.out.println("This puzzle is impossible to solve.");
            return;
        }

        while (!isSolved(start, goal)) {
            g++;
            moveBest(start, goal);
            print(start);
        }

        System.out.println("Solved in " + g + " moves.");
    }
}

/*
Test Cases
1 2 3 -1 4 6 7 5 8
1 2 3 4 5 6 7 8 -1

1 2 3 4 8 -1 7 6 5
1 2 3 4 5 6 7 8 -1


1 2 3 4 5 6 -1 8 7
1 2 3 4 5 6 7 8 -1

*/
