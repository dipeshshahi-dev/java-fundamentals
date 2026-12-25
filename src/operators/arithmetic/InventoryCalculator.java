package operators.arithmetic;

public class InventoryCalculator {
    public static void main (String[] args) {

        int initialStock = 50;
        int deliveredProducts = 25;
        int soldProducts = 12;
        int pricePerBox = 40;
        int productsPerBox = 8;

        //Initial inventory details
        int currentStock = initialStock + deliveredProducts;
        System.out.println("Stock after delivery: " + currentStock);

        currentStock = currentStock - soldProducts;
        System.out.println("Stock after sales: " + currentStock);


        //Update stock level
        ++currentStock;     // Add one returned product to stock
        System.out.println("Stock after return: " + currentStock);

        --currentStock;     // Remove one damaged product from stock
        System.out.println("Stock after damage: " + currentStock);


        //Calculate packaging details
        int filledBoxes = currentStock / productsPerBox; // Calculate the number of full boxes
        int unpackedProducts = currentStock % productsPerBox;


        //Calculate the total value of full boxes
        int totalBoxValue = filledBoxes * pricePerBox;

        System.out.println("Number of completely filled boxes : "  + filledBoxes);
        System.out.println("Unpacked products: " + unpackedProducts);
        System.out.println("Total box value: £" + totalBoxValue);
    }
}