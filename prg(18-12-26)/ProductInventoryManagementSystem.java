
class Product {
    int productId;
    String name;
    double price;

    // Common tax percentage
    static double tax = 18.0;

    // Constructor
    Product(int id, String n, double p) {
        productId = id;
        name = n;
        price = p;
    }

    // Static method to change tax
    static void changeTax(double newTax) {
        tax = newTax;
    }

    // Static method to calculate final price
    static double calculateFinalPrice(double price) {
        return price + (price * tax / 100);
    }

    // Display product details and final price
    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Original Price: Rs." + price);
        System.out.println("Tax Percentage: " + tax + "%");
        System.out.println("Final Price: Rs." + calculateFinalPrice(price));
        System.out.println("---------------------------");
    }
}

public class ProductInventoryManagementSystem {
    public static void main(String[] args) {

        // Creating product objects
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Headphones", 2000);

        // Before tax revision
        System.out.println("BEFORE TAX REVISION");
        p1.display();
        p2.display();
        p3.display();

        // Changing common tax percentage
        Product.changeTax(12.0);

        // After tax revision
        System.out.println("AFTER TAX REVISION");
        p1.display();
        p2.display();
        p3.display();

        // Calculating final price without creating an object
        System.out.println("WITHOUT CREATING OBJECT");
        double result = Product.calculateFinalPrice(1000);
        System.out.println("Final Price: Rs." + result);
    }
}
