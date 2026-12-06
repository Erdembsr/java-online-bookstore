package bookstore;

import java.io.IOException;
import java.util.Scanner;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

/**
 * Handles order calculation, payment and logging.
 */
public class OrderProcessor {

    private static final Logger logger = Logger.getLogger(OrderProcessor.class.getName());

    static {
        try {
            FileHandler fileHandler = new FileHandler("orders.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            fileHandler.setLevel(Level.INFO);
            logger.addHandler(fileHandler);
            logger.setLevel(Level.INFO);
            logger.setUseParentHandlers(false); // log to the file only, keep the console clean
        } catch (IOException e) {
            System.err.println("Could not set up the log file: " + e.getMessage());
        }
    }

    /** Simulated available stock. */
    private static final int AVAILABLE_STOCK = 50;

    /**
     * Calculates the total price for the given price and quantity.
     *
     * @throws IllegalArgumentException if price or quantity is not greater than 0
     * @throws OutOfStockException      if quantity is greater than AVAILABLE_STOCK
     */
    public static double calculateOrderTotal(double price, int quantity) throws OutOfStockException {
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be higher than 0");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be higher than 0");
        }
        if (quantity > AVAILABLE_STOCK) {
            throw new OutOfStockException("Only " + AVAILABLE_STOCK
                    + " items are in stock, but " + quantity + " were requested");
        }
        return price * quantity;
    }

    /**
     * Simulates a payment process. Run with "java -ea" to enable the assertion.
     */
    public static void processPayment(double totalPrice) {
        assert totalPrice > 0 : "Total price must be greater than 0";
        System.out.println("Payment successful for amount: $" + totalPrice);
    }

    /**
     * Handles user input and runs the full order flow. Keeps asking until an
     * order succeeds.
     */
    public void placeOrder() {
        Scanner scanner = new Scanner(System.in);
        boolean ordered = false;

        while (!ordered) {
            System.out.print("Enter price: ");
            if (!scanner.hasNextDouble()) {
                String bad = scanner.next(); // consume the invalid token
                System.out.println("Please enter a valid price!");
                logger.warning("Invalid price input: " + bad);
                continue;
            }
            double price = scanner.nextDouble();

            System.out.print("Enter quantity: ");
            if (!scanner.hasNextInt()) {
                String bad = scanner.next();
                System.out.println("Please enter a valid quantity!");
                logger.warning("Invalid quantity input: " + bad);
                continue;
            }
            int quantity = scanner.nextInt();

            try {
                double total = calculateOrderTotal(price, quantity);
                System.out.println("Total price: $" + total);
                processPayment(total);
                logger.info("Order completed: price=" + price + ", quantity=" + quantity
                        + ", total=" + total);
                ordered = true;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
                logger.warning("Invalid order: " + e.getMessage());
            } catch (OutOfStockException e) {
                System.out.println("Error: " + e.getMessage());
                logger.severe("Out of stock: " + e.getMessage());
            }
        }

        scanner.close();
    }
}
