public class Order {

    private static int countOrders;
    private int idOrder;

    private Product[] products;
    private int countProducts;

    private static final int MAX_PRODUCTS = 10;

    public Order() {
        this.idOrder = ++countOrders;
        this.products = new Product[MAX_PRODUCTS];
    }

    public void addProduct(Product product) {

        if(countProducts < MAX_PRODUCTS){
            products[countProducts] = product;
            countProducts++;
        }else{
            System.out.println("Maximum products reached.");
        }
    }

    public double calculateTotal() {

        double total = 0;

        for(int i = 0; i < countProducts; i++){
            total += products[i].getPrice();
        }

        return total;
    }

    public void showOrder() {

        System.out.println("Order ID: " + idOrder);

        for(int i = 0; i < countProducts; i++){
            System.out.println(products[i]);
        }

        System.out.println("Total: $" + calculateTotal());
    }
}
