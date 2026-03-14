package RestaurantOrders;
public class Main {

    public static void main(String[] args) {

        RestaurantOrders system = new RestaurantOrders();

        system.addOrder("Burger");
        system.addOrder("Pizza");
        system.addOrder("Salad");

        system.prepareOrder();
        system.prepareOrder();
        system.prepareOrder();
        system.prepareOrder(); // empty queue case
    }
}