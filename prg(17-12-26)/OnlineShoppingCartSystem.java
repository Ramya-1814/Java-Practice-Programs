class Cart{
    int cartCount = 0;
    static int totalCount = 0;
    void addProducts(int count){
        cartCount += count;
        totalCount += count;
    }

    void displayCart(){
        System.out.println("Products in Cart: " + cartCount);
    }

    static void displayTotalCount(){
        System.out.println("Overall Products in Cart: " + totalCount);
    }
}

public class OnlineShoppingCartSystem{
    public static void main(String[] args){
        Cart c1 = new Cart();
        Cart c2 = new Cart();
        Cart c3 = new Cart();
        Cart c4 = new Cart();

        c1.addProducts(3);
        c2.addProducts(4);
        c3.addProducts(5);
        c4.addProducts(6);

        System.out.println("Customer 1:");
        c1.displayCart();

        System.out.println("Customer 2:");
        c2.displayCart();
        
        System.out.println("Customer 3:");
        c3.displayCart();
        
        System.out.println("Customer 4:");
        c4.displayCart();

        Cart.displayTotalCount();
    }
}