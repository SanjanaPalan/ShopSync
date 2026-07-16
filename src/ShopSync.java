import java.util.Scanner;

public class ShopSync {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        InventoryManager manager = new InventoryManager();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("        SHOPSYNC");
            System.out.println(" Product Inventory Management");
            System.out.println("================================");

            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    manager.addProduct();
                    break;

                case 2:
                    manager.viewProducts();
                    break;

                case 3:
                    manager.searchProduct();
                    break;

                case 4:
                    manager.updateProduct();
                    break;

                case 5:
                    manager.deleteProduct();
                    break;

                case 6:
                    System.out.println("Thank you for using ShopSync!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}