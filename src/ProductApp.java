

public class ProductApp {
    public static void main(String[] args) {
        String[] products = {"Cozy Nights Monarch", "Restonic Barbados", "Sealy Phuket"};
        int[][] sales = {
                {25, 18, 20}, // Cozy = 63
                {15, 10, 12}, // Restonic = 37
                {18, 15, 20}  // Sealy = 53
        };
        Product product = new Product(products, sales);
        PrintProduct printer = new PrintProduct();
        printer.PrintReport(products, sales, product);
    }
}


