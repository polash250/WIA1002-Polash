/** Preloads locations, routes and flights (the menu has no "add flight" option). */
public class SampleData {

    public static void loadMap(Graph graph) {
        String[] locations = {"CheckIn", "Security", "Sorting", "GateA1", "GateA2", "GateB1", "GateB2"};
        for (String name : locations) {
            graph.addLocation(name);
        }
        // distance in metres
        graph.addRoute("CheckIn", "Security", 50);
        graph.addRoute("Security", "Sorting", 80);
        graph.addRoute("Sorting", "GateA1", 120);
        graph.addRoute("Sorting", "GateB1", 200);
        graph.addRoute("GateA1", "GateA2", 60);
        graph.addRoute("GateA2", "GateB1", 90);
        graph.addRoute("GateB1", "GateB2", 70);
    }

    public static void loadFlights(LinkedList<Flight> flights) {
        flights.add(new Flight("MH603", "Singapore", "A1", 900));
        flights.add(new Flight("AK512", "Penang", "A2", 1030));
        flights.add(new Flight("MH128", "Melbourne", "B1", 1215));
        flights.add(new Flight("SQ105", "Singapore", "B2", 1500));
    }
}
