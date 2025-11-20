
public class GraphColoringCSP {

    static int V; // Number of vertices
    static int[][] graph; // Adjacency matrix
    static int[] color; // color[i] = color assigned to vertex i

    // Function to check if it's safe to color vertex v with color c
    static boolean isSafe(int v, int c) {
        for (int i = 0; i < V; i++) {
            if (graph[v][i] == 1 && color[i] == c) {
                return false; // adjacent vertex has same color
            }
        }
        return true;
    }

    // Recursive utility function to solve graph coloring
    static boolean solve(int v, int m) {
        if (v == V) {
            return true; // All vertices colored
        }

        for (int i = 1; i <= m; i++) {
            if (isSafe(v, i)) {
                color[v] = i; // Assign color
                if (solve(v + 1, m)) {
                    return true;
                }
                color[v] = 0; // Backtrack
            }
        }
        return false; // No valid color found
    }

    static void graphColoring(int m) {
        color = new int[V];

        if (!solve(0, m)) {
            System.out.println("Solution does not exist.");
            return;
        }

        System.out.println("Solution exists! Colors assigned are:");
        for (int i = 0; i < V; i++) {
            System.out.println("Vertex " + i + " --> Color " + color[i]);
        }
    }

    public static void main(String[] args) {
        // Example Graph:
        V = 4;
        graph = new int[][] {
            {0, 1, 1, 1},
            {1, 0, 1, 0},
            {1, 1, 0, 1},
            {1, 0, 1, 0}
        };
        int m = 3; // Number of colors
        graphColoring(m);
    }
}
