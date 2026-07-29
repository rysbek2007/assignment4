import java.util.*;

public class Task3 {

    static Map<String, List<String>> graph = new HashMap<>();

    static void addEdge(String a, String b) {
        graph.putIfAbsent(a, new ArrayList<>());
        graph.putIfAbsent(b, new ArrayList<>());
        graph.get(a).add(b);
        graph.get(b).add(a);
    }

    static void dfs(String vertex, Set<String> visited) {
        visited.add(vertex);
        System.out.print(vertex + " ");

        for (String neighbor : graph.get(vertex)) {
            if (!visited.contains(neighbor)) {
                dfs(neighbor, visited);
            }
        }
    }

    static void bfs(String start) {
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(start);
        queue.offer(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            System.out.print(current + " ");

            for (String neighbor : graph.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.offer(neighbor);
                }
            }
        }
    }

    public static void main(String[] args) {

        addEdge("A", "C");
        addEdge("A", "B");
        addEdge("A", "D");

        addEdge("B", "C");
        addEdge("B", "E");
        addEdge("B", "G");

        addEdge("C", "D");

        addEdge("E", "G");
        addEdge("E", "F");

        addEdge("F", "G");

        System.out.println("DFS Traversal:");
        dfs("A", new HashSet<>());

        System.out.println();

        System.out.println("BFS Traversal:");
        bfs("A");
    }
}