package operators.assignment;

public class WarehouseInventory {
    public static void main (String[] args) {

        int initialStock = 120;
        int additionalStock = 80;
        int soldProducts = 35;
        int productPerBox = 12;

        System.out.println("===== WAREHOUSE INVENTORY SYSTEM =====");
        System.out.println("Initial Stock: " + initialStock);


        //Initial inventory details
        int currentStock = initialStock;
        currentStock += additionalStock;
        System.out.println("Stock after delivery: " + currentStock);


        //Remaining stock after sales
        currentStock -= soldProducts;
        System.out.println("Stock after sales: " + currentStock);


        //Double the remaining stock for promotion
        currentStock *= 2;
        int filledBoxes = currentStock;
        int remainingProducts = currentStock;
        System.out.println("Stock after promotional offer: " + currentStock);

        // Calculate packing details
        filledBoxes /= productPerBox;
        remainingProducts %= productPerBox;
        System.out.println("Completely filled boxes: " + filledBoxes);
        System.out.println("Remaining unpacked products: " + remainingProducts);
    }
}
