package delivery;

public class Main {

    public static void main(String[] args) {
        Stop route = new Stop("Lisboa", 1,
                new Stop("Coimbra", 3,
                        new Stop("Porto", 2, null)));

        System.out.println("Route: " + route.route());
        System.out.println("Parcels: " + route.totalParcels());
        System.out.println("Numbered: " + route.numberedRoute());

        System.out.println("Stops: " + route.countStops());
        System.out.println("First with at least 2: " + route.firstCityWithAtLeast(2));
        System.out.println("Way back: " + route.returnRoute());
        System.out.println("Coimbra is stop " + route.positionOf("Coimbra"));
    }
}
