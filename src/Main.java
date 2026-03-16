package src;

/**
 * Main class for demonstrating work with Product and ProductArray.
 */
public class Main {

    public static void main(String[] args) {
        // Create array for 10 elements
        ProductArray products = new ProductArray(10);

        // Insert 5 products
        products.insert(1, "Milk", 123456L, "Nestle", 35.5, 7, 10);
        products.insert(2, "Bread", 223344L, "KyivBread", 20.0, 3, 5);      // manufacturer not in allowed list
        products.insert(3, "Milk", 556677L, "Galicia", 40.0, 10, 20);
        products.insert(4, "Tea", 998877L, "Roshen", -5.0, 365, 2);         // negative price
        products.insert(5, "Cheese", 445566L, "Roshen", 80.0, 30, 15);

        // Display all products
        products.displayAll();

        // Show only products with name "Milk"
        products.showByName("Milk");
    }
}

