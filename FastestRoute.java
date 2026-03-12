import java.util.*;

/**
 * Class to find the fastest route between two points on a map using Dijkstra's algorithm.
 */
public class FastestRoute {

    /**
     * Finds the fastest route between two points on a map using Dijkstra's algorithm.
     *
     * This method takes a list of roads connecting various points on the map, the starting point for the route and the ending point
     * for the route as parameters. It computes the fastest routes from the starting point to all other points on the map using
     * Dijkstra's algorithm, then writes the fastest route details to a file.
     *
     * @param roads List of roads connecting various points on the map. Each road is represented by a Road object containing
     *              the starting point, ending point, distance, and an ID.
     * @param startAndEndPoints Array containing the starting point (index 0) and the ending point (index 1) for the route.
     * @param barelyConnected Boolean indicating whether the graph is barely connected or not (affecting file output format).
     * @param output String specifying the output file name where the fastest route will be written.
     * @return List of roads representing the fastest route between the starting and ending points.
     */
    public static List<Road> fastestRoute(List<Road> roads, String[] startAndEndPoints, Boolean barelyConnected, String output) {
        String start = startAndEndPoints[0];
        String end = startAndEndPoints[1];
        Map<String, Integer> distance = new HashMap<>(); // Holds the shortest distances from the start point to each point
        Map<String, String> previous = new HashMap<>(); // Holds the previous processed point in the fastest route for each point

        // Priority queue to select the next road with minimum distance
        PriorityQueue<Road> minDistanceQueue = new PriorityQueue<>(Comparator.comparingInt((Road r) -> distance.get(r.startPoint)).thenComparingInt(r -> r.id));

        Map<String, List<Road>> graph = new HashMap<>(); // Represents the map with points and connecting roads
        for (Road road : roads) {
            // Add the road to the graph from both start and end points to support bidirectional paths
            graph.computeIfAbsent(road.startPoint, k -> new ArrayList<>()).add(road);
            graph.computeIfAbsent(road.endPoint, k -> new ArrayList<>()).add(new Road(road.endPoint, road.startPoint, road.distance, road.id));
        }

        for (String node : graph.keySet()) {
            distance.put(node, Integer.MAX_VALUE); // Initially set all distances to infinity
        }
        distance.put(start, 0); // Distance from start to itself is 0
        minDistanceQueue.offer(new Road(start, null, 0, 0)); // Add the start point to the priority queue with distance 0

        // Dijkstra's algorithm main loop
        while (!minDistanceQueue.isEmpty()) {
            // Get the distance to the current point, retrieve the current point, and retrieve the road with the minimum distance
            Road currentRoad = minDistanceQueue.poll();
            String currentPoint = currentRoad.startPoint;
            int currentDistance = currentRoad.distance;

            // If the current distance is greater than the recorded shortest distance, skip processing
            if (currentDistance > distance.get(currentPoint)) continue;

            // Update the distance if it's shorter than the current distance
            for (Road road : graph.get(currentPoint)) {
                int newDistance = currentDistance + road.distance;
                if (newDistance < distance.get(road.endPoint)) {
                    distance.put(road.endPoint, newDistance);
                    previous.put(road.endPoint, currentPoint);
                    minDistanceQueue.offer(new Road(road.endPoint, null, newDistance, road.id)); // Add the road to the priority queue
                }
            }
        }

        // Reconstruct the fastest route from end to start using the previous map
        String current = end;
        List<Road> fastestRoute = new ArrayList<>();

        while (previous.containsKey(current)) {
            String prev = previous.get(current);

            for (Road road : roads) {
                if ((road.startPoint.equals(prev) && road.endPoint.equals(current)) || (road.startPoint.equals(current) && road.endPoint.equals(prev))) {
                    fastestRoute.add(road);
                    break;
                }
            }

            current = prev;
        }

        // Reverse the path to get it from start to end
        Collections.reverse(fastestRoute);

        RoadOutput.writeFastestRoute(output, fastestRoute, start, end, barelyConnected);

        return fastestRoute;
    }
}
