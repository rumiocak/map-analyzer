import java.util.*;

/**
 * Class to build a barely connected map (Minimum Spanning Tree) from a list of roads using the Union-Find data structure.
 *
 * The Union-Find data structure is used to manage and merge the sets of connected points while building the Minimum Spanning Tree.
 * Specifically, the 'find' method is used to determine the root of each point, and the 'union' method is used to merge two sets
 * when a new road is added to the Minimum Spanning Tree.
 */
public class BarelyConnectedMap {
    // Map to keep track of the parent nodes for Union-Find operations
    private final static Map<String, String> parent = new HashMap<>();

    /**
     * Builds a barely connected map (Minimum Spanning Tree) from a list of roads.
     *
     * @param roads List of roads, each represented by a `Road` object containing distance, ID, start point, and end point.
     * @return List of `Road` objects representing the Minimum Spanning Tree.
     */
    public static List<Road> buildBarelyConnectedMap(List<Road> roads, String output) {
        // Sort the roads by distance and then by ID
        roads.sort(Comparator.comparingInt((Road r) -> r.distance).thenComparingInt(r -> r.id));

        // List to hold the roads that form the barely connected map
        List<Road> barelyConnectedMap = new ArrayList<>();

        // Iterate through the sorted roads to build the Minimum Spanning Tree
        for (Road road : roads) {
            String rootStart = find(road.startPoint);
            String rootEnd = find(road.endPoint);

            // Check if adding this road would create a cycle by seeing if the start and end points
            // are already in the same root, add this road to the MST if it doesn't create a cycle
            if (!rootStart.equals(rootEnd)) {
                barelyConnectedMap.add(road);

                // Unite the two components by connecting their roots, effectively merging them
                union(road.startPoint, road.endPoint);
            }
        }

        RoadOutput.writeBarelyConnectedMap(output, barelyConnectedMap);

        return barelyConnectedMap;
    }

    /**
     * Finds the root of the given point using path compression.
     *
     * @param point The point for which to find the root.
     * @return The root of the point.
     */
    private static String find(String point) {
        if (!parent.containsKey(point)) {
            parent.put(point, point);
        }
        if (!point.equals(parent.get(point))) {
            // Path compression: Make the parent of node its root directly
            parent.put(point, find(parent.get(point)));
        }
        return parent.get(point);
    }

    /**
     * Unites two sets by connecting their roots.
     *
     * @param point1 The first node.
     * @param point2 The second node.
     */
    private static void union(String point1, String point2) {
        String root1 = find(point1);
        String root2 = find(point2);
        if (!root1.equals(root2)) {
            parent.put(root1, root2);
        }
    }
}