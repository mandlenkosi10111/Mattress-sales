

public class Product implements IProduct {
    private String[] products;
    private int[][] sales;

    public Product(String[] products, int[][] sales) {
        this.products = products;
        this.sales = sales;
    }

    @Override
    public int GetTotalProductsSold() {
        int total = 0;
        for (int i = 0; i < sales.length; i++) {
            for (int j = 0; j < sales[i].length; j++) {
                total += sales[i][j];
            }
        }
        return total; // 153
    }

    @Override
    public double GetAverageProductSold() {
        int count = sales.length * sales[0].length; // 3 x 3 = 9
        return (double) GetTotalProductsSold() / count; // 153 / 9 = 17
    }

    @Override
    public String GetMostPopularProduct() {
        int topPos = 0;
        int topTotal = -1;
        for (int i = 0; i < sales.length; i++) {
            int prodTotal = 0;
            for (int j = 0; j < sales[i].length; j++) prodTotal += sales[i][j];
            if (prodTotal > topTotal) {
                topTotal = prodTotal;
                topPos = i;
            }
        }
        return products[topPos]; // Cozy Nights Monarch = 63
    }
}

