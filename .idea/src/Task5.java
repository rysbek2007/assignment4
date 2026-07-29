import java.util.*;

public class Task5 {

    static class Edge {
        String destination;
        int weight;

        Edge(String destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    static Map<String, List<Edge>> graph = new HashMap<>();

    static void addEdge(String from, String to, int weight) {
        graph.putIfAbsent(from, new ArrayList<>());
        graph.putIfAbsent(to, new ArrayList<>());

        graph.get(from).add(new Edge(to, weight));
        graph.get(to).add(new Edge(from, weight));
    }

    public static void main(String[] args) {

        addEdge("Edinburgh", "Perth", 100);
        addEdge("Edinburgh", "Stirling", 50);
        addEdge("Edinburgh", "Glasgow", 70);
        addEdge("Stirling", "Perth", 40);
        addEdge("Stirling", "Glasgow", 50);
        addEdge("Perth", "Dundee", 60);

        dijkstra("Edinburgh");
    }

    static void dijkstra(String source) {

        Map<String, Integer> distance = new HashMap<>();
        Map<String, String> previous = new HashMap<>();

        for (String city : graph.keySet()) {
            distance.put(city, Integer.MAX_VALUE);
        }

        distance.put(source, 0);

        PriorityQueue<String> pq =
                new PriorityQueue<>(Comparator.comparingInt(distance::get));

        pq.add(source);

        while (!pq.isEmpty()) {

            String current = pq.poll();

            for (Edge edge : graph.get(current)) {

                int newDistance = distance.get(current) + edge.weight;

                if (newDistance < distance.get(edge.destination)) {
                    distance.put(edge.destination, newDistance);
                    previous.put(edge.destination, current);

                    pq.remove(edge.destination);
                    pq.add(edge.destination);
                }
            }
        }

        System.out.println("Shortest Distance to Dundee: "
                + distance.get("Dundee"));

        List<String> path = new ArrayList<>();

        String city = "Dundee";

        while (city != null) {
            path.add(city);
            city = previous.get(city);
        }

        Collections.reverse(path);

        System.out.println("Shortest Path:");
        System.out.println(String.join(" -> ", path));
    }
}