package bookstore;

/**
 * Entry point for the Online Bookstore application.
 */
public class Main {

    public static void main(String[] args) {
        OrderProcessor orderProcessor = new OrderProcessor();
        orderProcessor.placeOrder();
    }
}
