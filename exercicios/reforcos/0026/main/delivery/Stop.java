package delivery;

// One stop of a delivery route. Each stop only knows the next one;
// the last stop has next == null.
public record Stop(String city, int parcels, Stop next) {

    // ---------- Worked examples (read them, don't change them) ----------

    // Aggregate: parcels from this stop to the end of the route.
    public int totalParcels() {
        if (next == null) {                       // 1. base case: last stop
            return parcels;
        }
        return parcels + next.totalParcels();     // 2. ask the next stop
                                                  // 3. my parcels + its answer
    }

    // Search: is this city on the route, from this stop onward?
    public boolean visits(String target) {
        if (city.equals(target)) {                // 1. base case: it's me
            return true;
        }
        if (next == null) {                       // 1. base case: nobody left
            return false;
        }
        return next.visits(target);               // 2 + 3. its answer is mine
    }

    // Transform: the route as text, "Lisboa > Coimbra > Porto".
    public String route() {
        if (next == null) {                       // 1. base case: last stop
            return city;
        }
        return city + " > " + next.route();       // 2 + 3. me in front of the rest
    }

    // One value travels down: "1. Lisboa > 2. Coimbra > 3. Porto".
    public String numberedRoute() {
        return numberedRoute(1);                  // this stop is number 1
    }

    private String numberedRoute(int number) {
        String me = number + ". " + city;
        if (next == null) {                       // 1. base case: last stop
            return me;
        }
        return me + " > " + next.numberedRoute(number + 1); // 2. the next one is number + 1
    }

    // ---------- Your turn ----------

    // Exercise A
    public int countStops() {
        throw new UnsupportedOperationException("TODO: Exercise A");
    }

    // Exercise B
    public String firstCityWithAtLeast(int minParcels) {
        throw new UnsupportedOperationException("TODO: Exercise B");
    }

    // Exercise C
    public String returnRoute() {
        throw new UnsupportedOperationException("TODO: Exercise C");
    }

    // Exercise D
    public int positionOf(String target) {
        throw new UnsupportedOperationException("TODO: Exercise D");
    }
}
