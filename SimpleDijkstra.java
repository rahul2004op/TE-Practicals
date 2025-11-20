import java.util.*;

public class SimpleDijkstra {
    public static void main(String[] args) {
        int V = 5; // Number of vertices
        int[][] graph = {
            {0, 4, 0, 0, 0},
            {4, 0, 8, 0, 0},
            {0, 8, 0, 7, 2},
            {0, 0, 7, 0, 9},
            {0, 0, 2, 9, 0}
        };

        int[] distance = new int[V];
        boolean[] visited = new boolean[V];

        // Initialize distances as infinity
        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[0] = 0; // Start from vertex 0

        for (int i = 0; i < V - 1; i++) {
            int min = Integer.MAX_VALUE;
            int u = -1;

            // Find the unvisited node with the smallest distance
            for (int v = 0; v < V; v++) {
                if (!visited[v] && distance[v] < min) {
                    min = distance[v];
                    u = v;
                }
            }

            visited[u] = true;

            // Update distances of neighbors
            for (int v = 0; v < V; v++) {
                if (graph[u][v] != 0 && !visited[v] &&
                    distance[u] + graph[u][v] < distance[v]) {
                    distance[v] = distance[u] + graph[u][v];
                }
            }
        }

        // Print shortest distances
        System.out.println("Vertex\tDistance from Source");
        for (int i = 0; i < V; i++) {
            System.out.println(i + "\t\t" + distance[i]);
        }
    }
}
