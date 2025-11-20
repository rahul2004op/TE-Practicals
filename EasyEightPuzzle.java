import java.util.Arrays;
import java.util.Scanner;

public class EasyEightPuzzle {

    static int moves = 0;

    // Print the puzzle
    static void printPuzzle(int[] puzzle) {
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0) System.out.println();
            if (puzzle[i] == -1) System.out.print("_ ");
            else System.out.print(puzzle[i] + " ");
        }
        System.out.println("\n");
    }

    // Manhattan distance
    static int calculateHeuristic(int[] current, int[] goal) {
        int h = 0;
        for (int i = 0; i < 9; i++) {
            if (current[i] == -1) continue;
            for (int j = 0; j < 9; j++) {
                if (current[i] == goal[j]) {
                    h += Math.abs(i / 3 - j / 3) + Math.abs(i % 3 - j % 3);
                }
            }
        }
        return h + moves;
    }

    // Check if solved
    static boolean isSolved(int[] current, int[] goal) {
        return Arrays.equals(current, goal);
    }

    // Try moving blank tile in all 4 directions and pick best one
    static void makeBestMove(int[] current, int[] goal) {
        int blank = 0;
        for (int i = 0; i < 9; i++)
            if (current[i] == -1) blank = i;

        int bestHeuristic = Integer.MAX_VALUE;
        int[] bestState = current.clone();

        int[] dx = {0, 0, -1, 1}; // left, right, up, down
        int[] dy = {-1, 1, 0, 0};

        for (int i = 0; i < 4; i++) {
            int x = blank / 3 + dx[i];
            int y = blank % 3 + dy[i];

            if (x >= 0 && x < 3 && y >= 0 && y < 3) {
                int newBlank = x * 3 + y;
                int[] temp = current.clone();

                // swap blank and new position
                temp[blank] = temp[newBlank];
                temp[newBlank] = -1;

                int h = calculateHeuristic(temp, goal);
                if (h < bestHeuristic) {
                    bestHeuristic = h;
                    bestState = temp;
                }
            }
        }

        System.arraycopy(bestState, 0, current, 0, 9);
    }

    // Check if puzzle is solvable
    static boolean isSolvable(int[] puzzle) {
        int inv = 0;
        for (int i = 0; i < 9; i++) {
            if (puzzle[i] == -1) continue;
            for (int j = i + 1; j < 9; j++) {
                if (puzzle[j] != -1 && puzzle[i] > puzzle[j]) {
                    inv++;
                }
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

        printPuzzle(start);

        if (!isSolvable(start)) {
            System.out.println("This puzzle cannot be solved.");
            return;
        }

        while (!isSolved(start, goal)) {
            moves++;
            makeBestMove(start, goal);
            printPuzzle(start);
        }

        System.out.println("Puzzle solved in " + moves + " moves.");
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
