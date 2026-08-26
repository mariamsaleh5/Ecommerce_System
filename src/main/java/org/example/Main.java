package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Store store = new Store();

        int choice;

        do {

            displayMenu();

            System.out.print("Enter your choice: ");

            // Make sure the user enters an integer
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid choice. Please enter a number.");
                scanner.next();
                System.out.print("Enter your choice: ");
            }

            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    // Add Product

                    System.out.print("Enter product ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter product name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter product price: ");
                    double price = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Enter product category: ");
                    String category = scanner.nextLine();

                    System.out.print("Enter stock quantity: ");
                    int stockQuantity = scanner.nextInt();
                    scanner.nextLine();

                    Product product = new Product(
                            id,
                            name,
                            price,
                            category,
                            stockQuantity
                    );
                    store.AddProduct(product);
                    break;

                case 2:
                    // Remove Product
                    System.out.print("Enter product ID: ");
                    int removeProductId = scanner.nextInt();
                    scanner.nextLine();

                    store.removeProduct(removeProductId);
                    break;

                case 3:
                    // Display All Products
                    store.DisplayProducts();
                    break;

                case 4:
                    // Search Product by ID
                    System.out.print("Enter product ID: ");
                    int searchProductId = scanner.nextInt();
                    scanner.nextLine();

                    Product product1 = store.findProduct(searchProductId);

                    if (product1 == null) {
                        System.out.println("Product does not exist.");
                    } else {
                        System.out.println(product1);
                    }
                    break;

                case 5:
                    // Show All Categories
                    store.ShowCategories();
                    break;

                case 6:
                    // Display Products Ordered by Price
                    store.displayProductsByPrice();
                    break;

                case 7:
                    // Create Order
                    System.out.print("Enter order ID: ");
                    int orderId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter customer name: ");
                    String customerName = scanner.nextLine();

                    store.CreateOrder(orderId, customerName);
                    break;

                case 8:
                    // Add Item to Order
                    System.out.print("Enter order ID: ");
                    int addOrderId = scanner.nextInt();

                    System.out.print("Enter product ID: ");
                    int addProductId = scanner.nextInt();

                    System.out.print("Enter quantity: ");
                    int quantity = scanner.nextInt();
                    scanner.nextLine();

                    store.AddItem(addOrderId, addProductId, quantity);
                    break;

                case 9:
                    // Remove Item from Order
                    System.out.print("Enter order ID: ");
                    int removeOrderId = scanner.nextInt();

                    System.out.print("Enter product ID: ");
                    int removeItemProductId = scanner.nextInt();
                    scanner.nextLine();

                    store.RemoveItem(removeOrderId, removeItemProductId);
                    break;

                case 10:
                    // Display Order
                    System.out.print("Enter order ID: ");
                    int displayOrderId = scanner.nextInt();
                    scanner.nextLine();

                    Order order = store.findOrder(displayOrderId);

                    if (order == null) {
                        System.out.println("Order does not exist.");
                    } else {
                        store.DisplayOrder(order);
                    }
                    break;

                case 11:
                    // Add Order to Shipping List
                    System.out.print("Enter order ID: ");
                    int shippingOrderId = scanner.nextInt();
                    scanner.nextLine();

                    store.AddShipping(shippingOrderId);
                    break;

                case 12:
                    // Ship Next Order
                    store.ShipNextOrder();
                    break;

                case 13:
                    // Cancel Order
                    System.out.print("Enter order ID: ");
                    int cancelOrderId = scanner.nextInt();
                    scanner.nextLine();

                    store.CancelOrder(cancelOrderId);
                    break;

                case 14:
                    // Search Order by ID
                    System.out.print("Enter order ID: ");
                    int searchOrderId = scanner.nextInt();
                    scanner.nextLine();

                    Order searchedOrder = store.findOrder(searchOrderId);

                    if (searchedOrder == null) {
                        System.out.println("Order does not exist.");
                    } else {
                        searchedOrder.displayOrder();
                    }
                    break;

                case 15:
                    // Add Review
                    System.out.print("Enter product ID: ");
                    int reviewProductId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter customer name: ");
                    String reviewCustomerName = scanner.nextLine();

                    System.out.print("Enter comment: ");
                    String comment = scanner.nextLine();

                    store.AddReview(
                            reviewProductId,
                            reviewCustomerName,
                            comment
                    );
                    break;

                case 16:
                    // Show All Reviews for a Product
                    System.out.print("Enter product ID: ");
                    int reviewsProductId = scanner.nextInt();
                    scanner.nextLine();

                    store.ShowReviews(reviewsProductId);
                    break;

                case 17:
                    // Remove Out-of-Stock Products
                    store.RemoveOut_of_Stock();
                    break;

                case 18:
                    // Display Orders Ordered by Total
                    store.displayOrdersByTotal();
                    break;

                case 19:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice. Please choose from 1 to 19.");
            }

            System.out.println();

        } while (choice != 19);

        scanner.close();
    }


    public static void displayMenu() {

        System.out.println("========================================");
        System.out.println("   E-Commerce Order & Inventory Manager");
        System.out.println("========================================");

        System.out.println("1.  Add Product");
        System.out.println("2.  Remove Product");
        System.out.println("3.  Display All Products");
        System.out.println("4.  Search Product by ID");
        System.out.println("5.  Show All Categories");
        System.out.println("6.  Display Products Ordered by Price");
        System.out.println("7.  Create Order");
        System.out.println("8.  Add Item to Order");
        System.out.println("9.  Remove Item from Order");
        System.out.println("10. Display Order");
        System.out.println("11. Add Order to the Shipping List");
        System.out.println("12. Ship Next Order");
        System.out.println("13. Cancel Order");
        System.out.println("14. Search Order by ID");
        System.out.println("15. Add Review to a Product");
        System.out.println("16. Show All Reviews for a Product");
        System.out.println("17. Remove Out-of-Stock Products");
        System.out.println("18. Display Orders Ordered by Total");
        System.out.println("19. Exit");

        System.out.println("========================================");
    }



}