# Online Bookstore (Java)

A small console application that processes a book order. It shows custom
checked exceptions, input validation, `assert` and logging with
`java.util.logging`.

## What it does

1. Asks for a price and a quantity (and asks again on invalid input).
2. Calculates the total price.
3. Rejects a quantity of 0 or less (`IllegalArgumentException`) and a quantity
   above the simulated stock of 50 (`OutOfStockException`).
4. Simulates the payment (an `assert` checks that the total is greater than 0).
5. Writes every step to `orders.log` (INFO, WARNING, SEVERE).

## Project structure

- `Main`: entry point
- `OrderProcessor`: order calculation, payment, input loop and logging
- `OutOfStockException`: custom checked exception
- `PaymentFailedException`: optional custom checked exception for payment failures

## Run

```
javac -d out src/bookstore/*.java
java -ea -cp out bookstore.Main
```

`-ea` enables the assertion in `processPayment`.

Example session:

```
Enter price: 12.5
Enter quantity: 80
Error: Only 50 items are in stock, but 80 were requested
Enter price: 12.5
Enter quantity: 4
Total price: $50.0
Payment successful for amount: $50.0
```
