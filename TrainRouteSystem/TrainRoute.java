package TrainRouteSystem;

class Station {

    String name;
    Station next;

    Station(String name) {
        this.name = name;
        this.next = null;
    }
}

public class TrainRoute {

    private Station head;

    TrainRoute() {
        head = null;
    }

    // Add station to the end
    void addStation(String name) {

        Station newStation = new Station(name);

        if (head == null) {
            head = newStation;
            return;
        }

        Station temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newStation;
    }

    // Insert station at specific position
    void insertStation(String name, int position) {

        Station newStation = new Station(name);

        if (position <= 0) {
            System.out.println("Invalid position");
            return;
        }

        if (position == 1) {
            newStation.next = head;
            head = newStation;
            return;
        }

        Station temp = head;
        int index = 1;

        while (temp != null && index < position - 1) {
            temp = temp.next;
            index++;
        }

        if (temp == null) {
            System.out.println("Position out of range");
            return;
        }

        newStation.next = temp.next;
        temp.next = newStation;
    }

    // Remove station by name
    boolean removeStation(String name) {

        if (head == null) {
            return false;
        }

        if (head.name.equals(name)) {
            head = head.next;
            return true;
        }

        Station temp = head;

        while (temp.next != null) {

            if (temp.next.name.equals(name)) {
                temp.next = temp.next.next;
                return true;
            }

            temp = temp.next;
        }

        return false;
    }

    // Print entire route
    void printRoute() {

        if (head == null) {
            System.out.println("Route is empty");
            return;
        }

        Station temp = head;

        System.out.print("Route: ");

        while (temp != null) {

            System.out.print(temp.name);

            if (temp.next != null) {
                System.out.print(" -> ");
            }

            temp = temp.next;
        }

        System.out.println();
    }

    // Find station
    boolean findStation(String name) {

        Station temp = head;

        while (temp != null) {

            if (temp.name.equals(name)) {
                return true;
            }

            temp = temp.next;
        }

        return false;
    }

    // Get route length
    int getRouteLength() {

        int count = 0;

        Station temp = head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        return count;
    }
}