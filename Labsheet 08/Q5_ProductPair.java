class Product<T, U> {
    private T productId;
    private U productPrice;

    Product(T productId, U productPrice) {
        this.productId = productId;
        this.productPrice = productPrice;
    }

    void display() {
        System.out.println("Product ID: " + productId
                + ", Product Price: " + productPrice);
    }
}

public class Q5_ProductPair {
    public static void main(String[] args) {
        Product<Integer, Double> p1 = new Product<>(1, 499.50);
        Product<Integer, Double> p2 = new Product<>(2, 799.00);
        Product<Integer, Double> p3 = new Product<>(3, 1299.99);

        p1.display();
        p2.display();
        p3.display();
    }
}
