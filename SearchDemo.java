/** Run this to test Polash's part on its own. */
public class SearchDemo {
    public static void main(String[] args) {
        Graph graph = new Graph();
        LinkedList<Flight> flights = new LinkedList<>();
        SampleData.loadMap(graph);
        SampleData.loadFlights(flights);

        LinkedList<Passenger> passengers = new LinkedList<>();
        passengers.add(new Passenger("P001", "Aisyah Rahman", "MH603"));
        passengers.add(new Passenger("P002", "Tan Wei Ming", "AK512"));

        Queue<Baggage> waiting = new Queue<>();
        waiting.enqueue(new Baggage("B001", "P001", 18.5));

        Stack<Baggage> cargo = new Stack<>();
        cargo.push(new Baggage("B002", "P002", 12.0));
        cargo.push(new Baggage("B003", "P002", 7.5));

        System.out.println("Locations: " + graph.getLocations());
        System.out.println("Passenger P001: " + SearchService.findPassengerById(passengers, "p001"));
        System.out.println("Name 'tan': " + SearchService.findPassengersByName(passengers, "tan"));
        System.out.println("Flight AK512: " + SearchService.findFlightByNo(flights, "AK512"));
        System.out.println("To Singapore: " + SearchService.findFlightsByDestination(flights, "singapore"));
        System.out.println("Bag B001 waiting: " + SearchService.findBagInQueue(waiting, "B001"));
        System.out.println("Bag B002 position in cargo: " + SearchService.findBagInStack(cargo, "B002"));
        System.out.println("Missing flight: " + SearchService.findFlightByNo(flights, "XX000"));
        System.out.println("Queue size still: " + waiting.size() + ", stack size still: " + cargo.size());
    }
}
