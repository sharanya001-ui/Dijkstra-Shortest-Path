
import java.util.*;

public class DijkstraAlgorithm {

    static class Node {
        int vertex;
        int distance;

        Node(int vertex, int distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
    }

    static void dijkstra(int[][] graph, int source, int destination) {
        int n = graph.length;

        int[] dist = new int[n];
        int[] parent = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        PriorityQueue<Node> pq = new PriorityQueue<>(
            Comparator.comparingInt(node -> node.distance)
        );

        dist[source] = 0;
        pq.add(new Node(source, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int u = current.vertex;

            if (visited[u]) {
                continue;
            }

            visited[u] = true;

            if (u == destination) {
                break;
            }

            for (int v = 0; v < n; v++) {
                if (graph[u][v] > 0 && !visited[v]) {
                    int newDist = dist[u] + graph[u][v];

                    if (newDist < dist[v]) {
                        dist[v] = newDist;
                        parent[v] = u;
                        pq.add(new Node(v, newDist));
                    }
                }
            }
        }

        if (dist[destination] == Integer.MAX_VALUE) {
            System.out.println("No path exists.");
            return;
        }

        Stack<Integer> path = new Stack<>();
        int current = destination;

        while (current != -1) {
            path.push(current);
            current = parent[current];
        }

        System.out.print("Shortest Path: ");
        while (!path.isEmpty()) {
            System.out.print(path.pop());
            if (!path.isEmpty()) {
                System.out.print(" -> ");
            }
        }

        System.out.println("\nTotal Distance: "
                           + dist[destination] + " km");
    }

    public static void main(String[] args) {

        // Locations: S=0, A=1, B=2, C=3, D=4, T=5

        int[][] graph = {
            {0, 4, 2, 0, 0, 0},
            {4, 0, 1, 5, 0, 0},
            {2, 1, 0, 8, 10, 0},
            {0, 5, 8, 0, 2, 6},
            {0, 0, 10, 2, 0, 3},
            {0, 0, 0, 6, 3, 0}
        };

        dijkstra(graph, 0, 5);
    }
}
