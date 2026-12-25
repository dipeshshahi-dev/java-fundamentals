package variables_dataTypes;

public class ProductInformation {
    public static void main (String[] args) {

        String productName = "Nescafe Gold Blend";
        int productId = 1001;
        String category = "Coffee";
        float price = 5.50f;
        int stockQuantity = 25;
        char productRating = 'A';
        double productWeight = 285.5d;
        boolean inStock = true;
        long barcode = 1234567891011L;

        //Display product information
        System.out.println("Product Name: " + productName);
        System.out.println("Product ID: " + productId);
        System.out.println("Category: " + category);
        System.out.println("Price: £" + price);
        System.out.println("Stock Quantity: " + stockQuantity);
        System.out.println("Product Rating: " + productRating);
        System.out.println("Product Weight: " + productWeight + "g");
        System.out.println("In Stock: " + inStock);
        System.out.println("Barcode: " + barcode);
    }
}
