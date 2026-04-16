public class Main {

    public static void main(String[] args) {

        Product p1 = new Product("Shirt", 25000);
        Product p2 = new Product("Jeans", 50000);
        Product p3 = new Product("Jacket", 85000);

        Order order1 = new Order();

        order1.addProduct(p1);
        order1.addProduct(p2);
        order1.addProduct(p3);

        order1.showOrder();
    }
}