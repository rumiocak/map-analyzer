import java.util.List;

public class MapAnalyzer {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: java8 MapAnalyzer input.txt output.txt");
            return;
        }

        String inputFile = args[0];
        String outputFile = args[1];

        // Read start and end points and roads from the input file
        String[] startAndEndPoints = RoadInput.readStartAndEndPoints(inputFile);
        List<Road> originalMap = RoadInput.readRoads(inputFile);

        // Find the fastest route on the original map
        List<Road> fastestRouteOriginal = FastestRoute.fastestRoute(originalMap, startAndEndPoints, false, outputFile);

        // Build the barely connected map and find the fastest route on it
        List<Road> barelyConnectedMap = BarelyConnectedMap.buildBarelyConnectedMap(originalMap, outputFile);
        List<Road> fastestRouteBarelyConnected = FastestRoute.fastestRoute(barelyConnectedMap, startAndEndPoints, true, outputFile);

        // Write analysis report to the output file
        RoadOutput.writeAnalysis(outputFile, originalMap, barelyConnectedMap, fastestRouteOriginal, fastestRouteBarelyConnected);
    }
}
