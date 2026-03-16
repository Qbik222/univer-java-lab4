package src;

/**
 * Product class describes a product with main fields and data validation.
 */
public class Product {

    // Product fields
    private int id;                  // Product identifier
    private String name;             // Product name
    private long upc;                // Universal product code
    private String manufacturer;     // Manufacturer
    private double price;            // Price
    private int shelfLife;           // Shelf life in days
    private int quantity;            // Quantity

    // Flag for tracking data correctness
    private boolean productFlag = true;

    // Helper string for printing price information
    private String priceString;

    /**
     * Default constructor.
     */
    public Product() {
    }

    // ===== GETTERS =====

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public long getUpc() {
        return upc;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public double getPrice() {
        return price;
    }

    public int getShelfLife() {
        return shelfLife;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isProductFlag() {
        return productFlag;
    }

    public String getPriceString() {
        return priceString;
    }

    // ===== SETTERS (with validation) =====

    public void setId(int id) {
        this.id = id;
    }

    /**
     * Set product name with restrictions.
     * Allowed values: "Milk", "Bread", "Cheese", "Tea".
     * If the name is different — add " (not in catalog)".
     */
    public void setName(String name) {
        if (name == null) {
            this.name = "Unknown product (not in catalog)";
            productFlag = false;
            return;
        }

        switch (name) {
            case "Milk":
            case "Bread":
            case "Cheese":
            case "Tea":
                this.name = name;
                break;
            default:
                this.name = name + " (not in catalog)";
                productFlag = false;
                break;
        }
    }

    public void setUpc(long upc) {
        this.upc = upc;
    }

    /**
     * Set manufacturer with restrictions.
     * Allowed values: "Roshen", "Nestle", "Galicia".
     * If different — add " (unknown manufacturer)".
     */
    public void setManufacturer(String manufacturer) {
        if (manufacturer == null) {
            this.manufacturer = "Unknown (unknown manufacturer)";
            productFlag = false;
            return;
        }

        switch (manufacturer) {
            case "Roshen":
            case "Nestle":
            case "Galicia":
                this.manufacturer = manufacturer;
                break;
            default:
                this.manufacturer = manufacturer + " (unknown manufacturer)";
                productFlag = false;
                break;
        }
    }

    /**
     * Set price with validation.
     * If price <= 0, print message "Price is invalid"
     * and set productFlag to false.
     */
    public void setPrice(double price) {
        if (price <= 0) {
            System.out.println("Price is invalid");
            this.price = 0;
            this.priceString = "0.00 (Price is invalid)";
            productFlag = false;
        } else {
            this.price = price;
            this.priceString = String.format("%.2f", price);
        }
    }

    public void setShelfLife(int shelfLife) {
        this.shelfLife = shelfLife;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * String representation of product.
     */
    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", upc=" + upc +
                ", manufacturer='" + manufacturer + '\'' +
                ", price=" + priceString +
                ", shelfLife=" + shelfLife +
                ", quantity=" + quantity +
                ", productFlag=" + productFlag +
                '}';
    }
}

