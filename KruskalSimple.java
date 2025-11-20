import java.util.*;

public class KruskalSimple {
    static int V = 4; // number of vertices

    static class Edge {
        int u, v, weight;
        Edge(int u, int v, int w) {
            this.u = u;
            this.v = v;
            this.weight = w;
        }
    }

    // Find root of a node
    static int find(int[] parent, int i) {
        if (parent[i] == i) return i;
        return find(parent, parent[i]);
    }

    // Union of two sets
    static void union(int[] parent, int x, int y) {
        int rootX = find(parent, x);
        int rootY = find(parent, y);
        parent[rootX] = rootY;
    }

    public static void main(String[] args) {
        // Create edge list
        List<Edge> edges = new ArrayList<>();
        edges.add(new Edge(0, 1, 10));
        edges.add(new Edge(0, 2, 6));
        edges.add(new Edge(0, 3, 5));
        edges.add(new Edge(1, 3, 15));
        edges.add(new Edge(2, 3, 4));

        // Sort edges by weight
        edges.sort(Comparator.comparingInt(e -> e.weight));

        // Initialize parent array
        int[] parent = new int[V];
        for (int i = 0; i < V; i++) parent[i] = i;

        System.out.println("Edge \tWeight");

        int count = 0;
        for (Edge e : edges) {
            int uRoot = find(parent, e.u);
            int vRoot = find(parent, e.v);

            if (uRoot != vRoot) {
                System.out.println(e.u + " - " + e.v + "\t" + e.weight);
                union(parent, e.u, e.v);
                count++;
                if (count == V - 1) break;
            }
        }
    }
}

