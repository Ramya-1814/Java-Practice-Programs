
class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    double finalPrice() {
        // Level 1: Return the original product price
        return price;
    }
}

class ElectronicProduct extends Product {
    int warranty;
    String brand;

    ElectronicProduct(int id, String name, double price,
                      int warranty, String brand) {
        super(id, name, price);
        this.warranty = warranty;
        this.brand = brand;
    }

    @Override
    double finalPrice() {
        // Level 2: Add 18% GST to the original price
        return super.finalPrice() * 1.18;
    }
}

class Smartphone extends ElectronicProduct {
    int ram;
    int storage;
    int battery;
    double exchangeDiscount = 2000;

    Smartphone(int id, String name, double price,
               int warranty, String brand,
               int ram, int storage, int battery) {

        super(id, name, price, warranty, brand);
        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
    }

    @Override
    double finalPrice() {
        // Level 3: Subtract exchange discount after adding GST
        return super.finalPrice() - exchangeDiscount;
    }
}

public class OnlineShopping {
    public static void main(String[] args) {

        Smartphone s = new Smartphone(
            101, "Smartphone", 20000,
            12, "Samsung", 8, 128, 5000
        );

        System.out.println("Product: " + s.name);
        System.out.println("Brand: " + s.brand);
        System.out.println("RAM: " + s.ram + " GB");
        System.out.println("Storage: " + s.storage + " GB");

        System.out.println("Final Price: Rs. " + s.finalPrice());
    }
}
