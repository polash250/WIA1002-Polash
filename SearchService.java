/**
 * Search Functions (requirement 4.10).
 * All searches are LINEAR SEARCH: check elements one by one. Time O(n).
 * Nothing is removed from any list, queue or stack while searching.
 */
public class SearchService {

    /** Find a passenger by ID. Returns null if not found. O(n) */
    public static Passenger findPassengerById(LinkedList<Passenger> passengers, String id) {
        for (Passenger p : passengers) {
            if (p.getPassengerId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    /** Find all passengers whose name contains the keyword. O(n) passengers checked. */
    public static LinkedList<Passenger> findPassengersByName(LinkedList<Passenger> passengers, String keyword) {
        LinkedList<Passenger> result = new LinkedList<>();
        for (Passenger p : passengers) {
            if (p.getName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }

    /** Find a flight by flight number. Returns null if not found. O(n) */
    public static Flight findFlightByNo(LinkedList<Flight> flights, String flightNo) {
        for (Flight f : flights) {
            if (f.getFlightNo().equalsIgnoreCase(flightNo)) {
                return f;
            }
        }
        return null;
    }

    /** Find all flights going to a destination. O(n) */
    public static LinkedList<Flight> findFlightsByDestination(LinkedList<Flight> flights, String destination) {
        LinkedList<Flight> result = new LinkedList<>();
        for (Flight f : flights) {
            if (f.getDestination().equalsIgnoreCase(destination)) {
                result.add(f);
            }
        }
        return result;
    }

    /** Find a bag that is still waiting in a queue. O(n) */
    public static Baggage findBagInQueue(Queue<Baggage> waiting, String bagId) {
        for (Baggage b : waiting) {
            if (b.getBagId().equalsIgnoreCase(bagId)) {
                return b;
            }
        }
        return null;
    }

    /**
     * Find a bag loaded on an aircraft (stack).
     * Returns its position from the top (1 = unloaded first), or -1 if not found. O(n)
     */
    public static int findBagInStack(Stack<Baggage> cargo, String bagId) {
        int position = 1;
        for (Baggage b : cargo) {
            if (b.getBagId().equalsIgnoreCase(bagId)) {
                return position;
            }
            position++;
        }
        return -1;
    }
}
