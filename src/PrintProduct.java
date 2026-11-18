
public class PrintProduct {
    public void PrintReport(String[] products, int[][] sales, Product p) {
        System.out.println("PRODUCT SALES REPORT - 2026");
        System.out.println("********************************************");
        for (int i = 0; i < products.length; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println("Enter number of sales for month " + (j+1) + " for " + products[i] + " mattress: " + sales[i][j]);
            }
        }
        System.out.println("********************************************");
        System.out.println("TOTAL PRODUCT SALES: " + p.GetTotalProductsSold());
        System.out.println("AVERAGE PRODUCT SALES: " + (int) p.GetAverageProductSold());
        System.out.println("MOST POPULAR PRODUCT: " + p.GetMostPopularProduct());
        System.out.println("********************************************");
    }
}