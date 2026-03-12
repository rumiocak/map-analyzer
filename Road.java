import java.util.List;

/**
 * Represents a road connecting two points.
 */
public class Road {
    String startPoint;
    String endPoint;
    int distance;
    int id;

    /**
     * Constructs a Road object with the given parameters.
     *
     * @param startPoint the starting point of the road
     * @param endPoint   the ending point of the road
     * @param distance   the distance of the road
     * @param id         the unique identifier of the road
     */
    public Road(String startPoint, String endPoint, int distance, int id) {
        this.startPoint = startPoint;
        this.endPoint = endPoint;
        this.distance = distance;
        this.id = id;
    }
}

/**
 * Utility class for operations related to roads.
 */
class RoadUtils {
    /**
     * Calculates the total distance of a list of roads.
     *
     * @param roads the list of roads
     * @return the total distance of the roads
     */
    public static int calculateTotalDistance(List<Road> roads) {
        int totalDistance = 0;
        for (Road road : roads) {
            totalDistance += road.distance;
        }
        return totalDistance;
    }
}