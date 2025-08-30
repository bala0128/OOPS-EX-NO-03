public class ShoppingCartExceptionDemo {
    public static void main(String[] args) {
        int[] itemPrices = {100, 200, 300};

        try {
            // 1. Arithmetic Exception demo
            int discount = 50;
            int numberOfItems = 0;   // division by zero
            int avgPrice = discount / numberOfItems; 
            System.out.println("Average Price: " + avgPrice);

            // 2. Array Index Out Of Bounds demo
            System.out.println("Accessing 4th item price: " + itemPrices[4]);

        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed! " + e);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Attempted to access invalid item index! " + e);

        } finally {
            System.out.println("Finally block executed → Closing billing system and releasing resources...");
        }

        System.out.println("Shopping cart billing continues after handling exceptions...");
    }
}
