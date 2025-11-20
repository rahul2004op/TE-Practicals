//package TEPracticals;

import java.util.*;

public class EightPuzzleSolver {

    static int g = 0; // Global move counter

    public static void print(int[] puzzle) {
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0) System.out.println();
            if (puzzle[i] == -1) System.out.print("_ ");
            else System.out.print(puzzle[i] + " ");
        }
        System.out.println("\n");
    }

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void moveLeft(int[] state, int pos) {
        swap(state, pos, pos - 1);
    }

    public static void moveRight(int[] state, int pos) {
        swap(state, pos, pos + 1);
    }

    public static void moveUp(int[] state, int pos) {
        swap(state, pos, pos - 3);
    }

    public static void moveDown(int[] state, int pos) {
        swap(state, pos, pos + 3);
    }

    public static int[] copy(int[] original) {
        return Arrays.copyOf(original, 9);
    }

    public static int heuristic(int[] state, int[] goal) {
        int h = 0;
        for (int i = 0; i < 9; i++) {
            if (state[i] == -1) continue;
            for (int j = 0; j < 9; j++) {
                if (state[i] == goal[j]) {
                    h += Math.abs((j - i) / 3) + Math.abs((j - i) % 3);
                    break;
                }
            }
        }
        return h + g;
    }

    public static void moveTile(int[] state, int[] goal) {
        int emptyAt = 0;
        for (int i = 0; i < 9; i++) {
            if (state[i] == -1) {
                emptyAt = i;
                break;
            }
        }

        int[] t1 = copy(state), t2 = copy(state), t3 = copy(state), t4 = copy(state);
        int f1 = Integer.MAX_VALUE, f2 = Integer.MAX_VALUE, f3 = Integer.MAX_VALUE, f4 = Integer.MAX_VALUE;

        int row = emptyAt / 3;
        int col = emptyAt % 3;

        if (col - 1 >= 0) {
            moveLeft(t1, emptyAt);
            f1 = heuristic(t1, goal);
        }
        if (col + 1 < 3) {
            moveRight(t2, emptyAt);
            f2 = heuristic(t2, goal);
        }
        if (row + 1 < 3) {
            moveDown(t3, emptyAt);
            f3 = heuristic(t3, goal);
        }
        if (row - 1 >= 0) {
            moveUp(t4, emptyAt);
            f4 = heuristic(t4, goal);
        }

        // Choose minimum f(n)
        if (f1 <= f2 && f1 <= f3 && f1 <= f4) {
            moveLeft(state, emptyAt);
        } else if (f2 <= f1 && f2 <= f3 && f2 <= f4) {
            moveRight(state, emptyAt);
        } else if (f3 <= f1 && f3 <= f2 && f3 <= f4) {
            moveDown(state, emptyAt);
        } else {
            moveUp(state, emptyAt);
        }
    }

    public static void solveEight(int[] start, int[] goal) {
        g++;
        moveTile(start, goal);
        print(start);
        int f = heuristic(start, goal);
        if (f == g) {
            System.out.println("Solved in " + f + " moves.");
            return;
        }
        solveEight(start, goal);
    }

    public static boolean solvable(int[] start) {
        int invrs = 0;
        for (int i = 0; i < 9; i++) {
            if (start[i] <= 1) continue;
            for (int j = i + 1; j < 9; j++) {
                if (start[j] == -1) continue;
                if (start[i] > start[j]) invrs++;
            }
        }
        return invrs % 2 == 0;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] start = new int[9];
        int[] goal = new int[9];

        System.out.println("Enter the start state (use -1 for blank):");
        for (int i = 0; i < 9; i++) start[i] = scanner.nextInt();

        System.out.println("Enter the goal state (use -1 for blank):");
        for (int i = 0; i < 9; i++) goal[i] = scanner.nextInt();

        print(start);

        if (solvable(start)) {
            solveEight(start, goal);
        } else {
            System.out.println("Impossible to Solve.");
        }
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
