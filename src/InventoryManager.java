import java.util.ArrayList;
import java.util.Scanner;

public class InventoryManager {

    ArrayList<Product> products = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    // Add Product
    public void addProduct() {

        System.out.print("Enter Product ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();
        sc.nextLine();

        Product product = new Product(id, name, category, price, quantity);

        products.add(product);

        System.out.println("\nProduct Added Successfully!");
    }

    // View Products
    public void viewProducts() {

        if (products.isEmpty()) {
            System.out.println("\nNo Products Available.");
            return;
        }

        for (Product p : products) {
            System.out.println(p);
        }
    }

    // Search Product
    public void searchProduct() {

        System.out.print("Enter Product ID: ");
        String id = sc.nextLine();

        for (Product p : products) {

            if (p.getProductId().equalsIgnoreCase(id)) {

                System.out.println("\nProduct Found!");
                System.out.println(p);
                return;
            }
        }

        System.out.println("Product Not Found.");
    }

    // Update Product
    public void updateProduct() {

        System.out.print("Enter Product ID: ");
        String id = sc.nextLine();

        for (Product p : products) {

            if (p.getProductId().equalsIgnoreCase(id)) {

                System.out.print("New Product Name: ");
                p.setProductName(sc.nextLine());

                System.out.print("New Category: ");
                p.setCategory(sc.nextLine());

                System.out.print("New Price: ");
                p.setPrice(sc.nextDouble());

                System.out.print("New Quantity: ");
                p.setQuantity(sc.nextInt());
                sc.nextLine();

                System.out.println("Product Updated Successfully!");
                return;
            }
        }

        System.out.println("Product Not Found.");
    }

    // Delete Product
    public void deleteProduct() {

        System.out.print("Enter Product ID: ");
        String id = sc.nextLine();

        for (Product p : products) {

            if (p.getProductId().equalsIgnoreCase(id)) {

                products.remove(p);

                System.out.println("Product Deleted Successfully!");
                return;
            }
        }

        System.out.println("Product Not Found.");
    }

}