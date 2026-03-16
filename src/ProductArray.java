package src;

/**
 * ProductArray class for working with an array of products.
 */
public class ProductArray {

    private Product[] arr;   // Array of products
    private int nElems;      // Number of elements in array

    /**
     * Constructor that creates an array with given size.
     *
     * @param max maximum number of elements
     */
    public ProductArray(int max) {
        arr = new Product[max];
        nElems = 0;
    }

    /**
     * Insert new product into array.
     * Creates Product object, calls its setters
     * and then puts product into array.
     */
    public void insert(int id, String name, long upc, String man,
                       double price, int shelf, int qty) {
        if (nElems >= arr.length) {
            System.out.println("Array is full, cannot insert new product.");
            return;
        }

        Product p = new Product();
        p.setId(id);
        p.setName(name);
        p.setUpc(upc);
        p.setManufacturer(man);
        p.setPrice(price);
        p.setShelfLife(shelf);
        p.setQuantity(qty);

        arr[nElems] = p;
        nElems++;
    }

    /**
     * Display all products.
     */
    public void displayAll() {
        System.out.println("=== All products ===");
        for (int i = 0; i < nElems; i++) {
            System.out.println(arr[i]);
        }
        System.out.println();
    }

    /**
     * Display products by name.
     * Only products where name equals searchName are printed.
     */
    public void showByName(String searchName) {
        System.out.println("=== Products with name: " + searchName + " ===");
        boolean found = false;
        for (int i = 0; i < nElems; i++) {
            Product p = arr[i];
            if (p != null && p.getName() != null && p.getName().equals(searchName)) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No products with such name found.");
        }
        System.out.println();
    }
}

