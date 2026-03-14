package RestaurantOrders;
class Node {
    String data;
    Node next;

    Node(String data) {
        this.data = data;
        this.next = null;
    }
}

class Queue {

    private Node front;
    private Node rear;

    Queue() {
        this.front = null;
        this.rear = null;
    }

    void enqueue(String value) {

        Node newNode = new Node(value);

        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    String dequeue() {

        if (isEmpty()) {
            return null;
        }

        String value = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return value;
    }

    String peek() {

        if (isEmpty()) {
            return null;
        }

        return front.data;
    }

    boolean isEmpty() {
        return front == null;
    }

    void display() {

        if (isEmpty()) {
            System.out.println("No pending orders");
            return;
        }

        Node temp = front;

        System.out.println("Pending Orders:");

        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}

public class RestaurantOrders {

    private Queue orders;

    RestaurantOrders() {
        orders = new Queue();
    }

    void addOrder(String order) {

        orders.enqueue(order);
        System.out.println("New order: " + order);
    }

    void prepareOrder() {

        String order = orders.dequeue();

        if (order == null) {
            System.out.println("No orders to prepare");
        } else {
            System.out.println("Preparing: " + order);
        }
    }

    void showNextOrder() {

        String order = orders.peek();

        if (order == null) {
            System.out.println("No orders waiting");
        } else {
            System.out.println("Next order: " + order);
        }
    }

    void showAllOrders() {
        orders.display();
    }
}