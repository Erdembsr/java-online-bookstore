package bookstore;

/**
 * Checked exception thrown when the requested quantity is not in stock.
 */
public class OutOfStockException extends Exception {

    public OutOfStockException(String message) {
        super(message);
    }
}
