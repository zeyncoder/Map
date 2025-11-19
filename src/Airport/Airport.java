package Airport;

import java.util.Map;
import java.util.TreeMap;
import java.util.Comparator;

public class Airport {
    public static void main(String[] args) {

        TreeMap<String, String> airports = new TreeMap<>();
        airports.put("JFK", "New York");
        airports.put("LHR", "London");
        airports.put("DXB", "Dubai");
        airports.put("GYD", "Baku");
        airports.put("NRT", "Tokyo");
        airports.put("CDG", "Paris");
        airports.put("FRA", "Frankfurt");
        airports.put("SIN", "Singapore");


        TreeMap<String, String> reverseAirports = new TreeMap<>(Comparator.reverseOrder());
        reverseAirports.putAll(airports);


        System.out.println("Sorted Airports");
        for (Map.Entry<String, String> entry : airports.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }


        System.out.println(" Reverse Sorted Airports ");
        for (Map.Entry<String, String> entry : reverseAirports.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }


        System.out.println("Null Key");
        try {
            airports.put(null, "Test City");
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
