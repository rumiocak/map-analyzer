import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RoadInput {

    /**
     * This method reads a file containing road information, where each line (except the first line) represents a road.
     * Each road is described by a starting point, an ending point, a distance, and an ID, separated by tabs.
     * It creates and returns a list of Road objects based on this information.
     *
     * @param path The name of the file to read from.
     * @return A list of Road objects representing the roads read from the file.
     */
    public static List<Road> readRoads(String path) {
        List<Road> roads = new ArrayList<>();

        try {
            File file = new File(path);
            Scanner scanner = new Scanner(file);

            // Skip the first line
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split("\t");

                // Create and add a Road object to the list
                String startPoint = parts[0];
                String endPoint = parts[1];
                int distance = Integer.parseInt(parts[2]);
                int id = Integer.parseInt(parts[3]);
                Road road = new Road(startPoint, endPoint, distance, id);
                roads.add(road);
            }

            scanner.close();
        } catch (FileNotFoundException e) {
            System.err.println("Error: The file '" + path + "' was not found. Please ensure the file exists and the path is correct.");
        }

        return roads;
    }

    /**
     * This method reads the first line of a file to extract the starting point and the ending point for the route.
     * These points are assumed to be the first two entries in the first line, separated by a tab.
     *
     * @param path The name of the file to read from.
     * @return An array containing the starting point (index 0) and the ending point (index 1).
     */
    public static String[] readStartAndEndPoints(String path) {
        String[] startAndEndPoints = new String[2];

        try {
            File file = new File(path);
            Scanner scanner = new Scanner(file);

            // Read the first line
            if (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split("\t");
                startAndEndPoints[0] = parts[0]; // Start point
                startAndEndPoints[1] = parts[1]; // End point
            }

            scanner.close();
        } catch (FileNotFoundException e) {
            System.err.println("Error: The file '" + path + "' was not found. Please ensure the file exists and the path is correct.");
        }

        return startAndEndPoints;
    }
}
