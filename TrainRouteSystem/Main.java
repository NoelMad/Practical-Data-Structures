package TrainRouteSystem;

public class Main {

    public static void main(String[] args) {

        TrainRoute route = new TrainRoute();

        route.addStation("Station A");
        route.addStation("Station B");
        route.addStation("Station C");

        route.printRoute();

        route.insertStation("Station X", 3);
        route.printRoute();

        route.removeStation("Station B");
        route.printRoute();

        System.out.println("Route length: " + route.getRouteLength());

        System.out.println("Find Station C: " + route.findStation("Station C"));
    }
}