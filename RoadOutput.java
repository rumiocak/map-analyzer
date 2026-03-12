import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.Locale;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class RoadOutput {

    /**
     * Writes details of the fastest route, including distance and road information, to the specified file.
     *
     * @param fastestRoute    List of Road objects representing the fastest route between the starting and ending points.
     * @param start           Starting point of the fastest route.
     * @param end             Ending point of the fastest route.
     * @param barelyConnected Boolean flag indicating whether the map is barely connected.
     * @param path          The file path where the shortest path details will be written.
     */
    public static void writeFastestRoute(String path, List<Road> fastestRoute, String start, String end, Boolean barelyConnected) {
        try (PrintStream ps = new PrintStream(new FileOutputStream(path, true))) {
            if (barelyConnected) {
                ps.println("Fastest Route from " + start + " to " + end + " on Barely Connected Map (" + RoadUtils.calculateTotalDistance(fastestRoute) + " KM):");
            } else {
                ps.println("Fastest Route from " + start + " to " + end + " (" + RoadUtils.calculateTotalDistance(fastestRoute) + " KM):");
            }

            for (Road road : fastestRoute) {
                ps.println(road.startPoint + "\t" + road.endPoint + "\t" + road.distance + "\t" + road.id);
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: The file '" + path + "' was not found. Please ensure the file exists and the path is correct.");
        }
    }

    /**
     * Writes the information of roads in a barely connected map to the specified file.
     *
     * @param barelyConnectedMap A list of Road objects representing the roads in the barely connected map
     * @param path             The file path where the barely connected map details will be written.
     */
    public static void writeBarelyConnectedMap(String path, List<Road> barelyConnectedMap) {
        try (PrintStream ps = new PrintStream(new FileOutputStream(path, true))) {
            ps.println("Roads of Barely Connected Map is:");
            for (Road road : barelyConnectedMap) {
                ps.println(road.startPoint + "\t" + road.endPoint + "\t" + road.distance + "\t" + road.id);
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: The file '" + path + "' was not found. Please ensure the file exists and the path is correct.");
        }
    }

    /**
     * Writes an analysis report to the specified file, including ratios of construction material usage and fastest route between different maps.
     *
     * @param path                 The file path where the analysis report will be written.
     * @param originalMap          The list of roads representing the original map.
     * @param barelyConnectedMap   The list of roads representing the barely connected map.
     * @param fastestRouteOriginal The list of roads representing the fastest route on the original map.
     * @param fastestRouteBarelyConnected The list of roads representing the fastest route on the barely connected map.
     */
    public static void writeAnalysis(String path, List<Road> originalMap, List<Road> barelyConnectedMap, List<Road> fastestRouteOriginal, List<Road> fastestRouteBarelyConnected) {
        int mapOriginal = RoadUtils.calculateTotalDistance(originalMap);
        int mapBarelyConnected = RoadUtils.calculateTotalDistance(barelyConnectedMap);
        int fastestOriginal = RoadUtils.calculateTotalDistance(fastestRouteOriginal);
        int fastestBarelyConnected = RoadUtils.calculateTotalDistance(fastestRouteBarelyConnected);

        String ratioOfConstruction = new DecimalFormat("0.00", new DecimalFormatSymbols(Locale.getDefault())).format(((double) mapBarelyConnected) / mapOriginal).replace(',', '.');
        String ratioOfFastest = new DecimalFormat("0.00", new DecimalFormatSymbols(Locale.getDefault())).format(((double) fastestBarelyConnected) / fastestOriginal).replace(',', '.');

        try (PrintStream ps = new PrintStream(new FileOutputStream(path, true))) {
            ps.println("Analysis:");
            ps.println("Ratio of Construction Material Usage Between Barely Connected and Original Map: " + ratioOfConstruction);
            ps.print("Ratio of Fastest Route Between Barely Connected and Original Map: " + ratioOfFastest);
        } catch (FileNotFoundException e) {
            System.err.println("Error: The file '" + path + "' was not found. Please ensure the file exists and the path is correct.");
        }
    }
}
