package sms;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.ArrayList;

/**
 * StockManagement is the main application class for the SMS.
 */
public class StockManagement {

    /**
     * Main method to run the program.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // 1. Welcome Message
        displayWelcome();

        // 2. User Info
        UserInfo user = new UserInfo();
        user.getName(scanner);

        // 3. Load Existing Data (Extension: User-specific)
        ArrayList<Product> existing = loadFromFile(user.getUserID());

        // 4. Check if user would like to add products (Requirement 3.1)
        System.out.println("\nWould you like to add any products?");
        int newProductsCount = getMaxProducts(scanner);
        
        // If user enters 0 and has no existing data, exit immediately.
        // If they have existing data, proceed to menu even if 0 new products are added.
        if (newProductsCount == 0 && existing.size() == 0) {
            displayExit(user);
            scanner.close();
            return;
        }

        // 5. Initialize Products Array (Total = Existing + New)
        int totalCapacity = existing.size() + newProductsCount;
        Product[] products = new Product[totalCapacity];
        
        // Fill array with existing products first
        for (int i = 0; i < existing.size(); i++) {
            products[i] = existing.get(i);
        }

        // 6. Add New Products to system (Requirement 3.1)
        for (int i = existing.size(); i < totalCapacity; i++) {
            System.out.println("\n--- Adding New Product " + (i - existing.size() + 1) + " of " + newProductsCount + " ---");
            addProduct(products, scanner);
            saveToFile(products, user.getUserID()); // Auto-save after each addition
        }

        // 7. Main Menu Loop - Only reached after products addition phase (Requirement 3.1)
        int choice;
        do {
            choice = getMenuChoice(scanner);
            if (choice != 0) {
                executeMenuChoice(choice, products, scanner);
                saveToFile(products, user.getUserID()); // Auto-save after updates
            }
        } while (choice != 0);

        // 8. Exit Message (Requirement 3.1)
        displayExit(user);
        scanner.close();
    }

    /**
     * Display welcome message, date, time, and group members.
     */
    public static void displayWelcome() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        System.out.println("========================================");
        System.out.println("  Welcome to the Stock Management System (SMS)");
        System.out.println("  Current Date and Time: " + now.format(formatter));
        System.out.println("  Group Members (Alphabetical Order):");
        System.out.println("  1. Ah Peng Wong");
        System.out.println("  2. Alice");
        System.out.println("  3. Bob");
        System.out.println("========================================\n");
    }

    /**
     * Display the exit message with user ID and name.
     */
    public static void displayExit(UserInfo user) {
        System.out.println("\n========================================");
        System.out.println("  Exiting the system...");
        System.out.println("  User ID   : " + user.getUserID());
        System.out.println("  User Name : " + user.getName());
        System.out.println("  Thank you for using the SMS!");
        System.out.println("========================================");
    }

    /**
     * Prompt user for maximum number of products to store.
     */
    public static int getMaxProducts(Scanner scanner) {
        int max = -1;
        while (max < 0) {
            System.out.print("Enter the maximum number of products to add (0 to exit): ");
            try {
                max = Integer.parseInt(scanner.nextLine());
                if (max < 0) {
                    System.out.println("Invalid input. Please enter 0 or a positive number.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer.");
            }
        }
        return max;
    }

    /**
     * Display all products and let the user select one.
     */
    public static int displayProductsForUpdate(Product[] products, Scanner scanner) {
        if (products.length == 0) {
            System.out.println("No products available.");
            return -1;
        }

        System.out.println("\n--- List of Products ---");
        for (int i = 0; i < products.length; i++) {
            if (products[i] != null) {
                System.out.println((i + 1) + ". " + products[i].getproduct_name());
            }
        }

        int choice = -1;
        while (choice < 1 || choice > products.length) {
            System.out.print("Select a product to update (1-" + products.length + "): ");
            try {
                choice = Integer.parseInt(scanner.nextLine());
                if (choice < 1 || choice > products.length) {
                    System.out.println("Invalid selection. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
        return choice - 1; // Return index
    }

    /**
     * Display the main menu and get user choice.
     */
    public static int getMenuChoice(Scanner scanner) {
        int choice = -1;
        while (choice < 0 || choice > 4) {
            System.out.println("\n--- SMS Menu ---");
            System.out.println("1. View products");
            System.out.println("2. Add stock");
            System.out.println("3. Deduct stock");
            System.out.println("4. Discontinue product");
            System.out.println("0. Exit");
            System.out.print("Please enter a menu option: ");
            try {
                choice = Integer.parseInt(scanner.nextLine());
                if (choice < 0 || choice > 4) {
                    System.out.println("Invalid choice. Only numbers between 0 and 4 are allowed.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
        return choice;
    }

    // Execute the appropriate methods
    public static void executeMenuChoice(int menuChoice, Product[] products, Scanner sc) {
        switch (menuChoice) {
            case 1:
                viewProducts(products);
                break;
            case 2:
                addStock(products, sc);
                break;
            case 3:
                deductStock(products, sc);
                break;
            case 4:
                discontinueProduct(products, sc);
                break;
            case 0:
                // Exit — handled in main()
                break;
            default:
                System.out.println("Invalid menu option.");
        }
    }

    // Allow user to add a refrigerator or TV product.
    public static void addProduct(Product[] products, Scanner sc) {
        // Find the next empty slot in the array
        int slot = -1;
        for (int i = 0; i < products.length; i++) {
            if (products[i] == null) {
                slot = i;
                break;
            }
        }
        if (slot == -1) {
            System.out.println("Product list is full.");
            return;
        }

        int type = 0;
        while (type < 1 || type > 3) {
            System.out.println("\nSelect product type:");
            System.out.println("1. Refrigerator");
            System.out.println("2. TV");
            System.out.println("3. Washing Machine (Extension)");
            System.out.print("Enter choice: ");
            if (sc.hasNextInt()) {
                type = sc.nextInt();
                if (type < 1 || type > 3) {
                    System.out.println("Only number 1, 2 or 3 allowed!");
                }
            } else {
                System.out.println("Only number 1, 2 or 3 allowed!");
                sc.next(); // discard invalid token
            }
        }

        if (type == 1) {
            addRefrigerator(products, sc, slot);
        } else if (type == 2) {
            addTV(products, sc, slot);
        } else {
            addWashingMachine(products, sc, slot);
        }
    }

    // Add product for washing machine
    public static void addWashingMachine(Product[] products, Scanner sc, int slot) {
        sc.nextLine(); // clear input buffer

        System.out.print("Please enter the Washing Machine brand name: ");
        String name = sc.nextLine();

        System.out.print("Please enter the cycle types: ");
        String cycleTypes = sc.nextLine();

        System.out.print("Please enter the drum capacity (kg): ");
        double drumCapacity = 0;
        while (true) {
            if (sc.hasNextDouble()) {
                drumCapacity = sc.nextDouble();
                sc.nextLine();
                break;
            } else {
                System.out.println("Invalid input. Please enter a numeric value.");
                sc.nextLine();
            }
        }

        System.out.print("Please enter the quantity available in stock: ");
        int quantity = 0;
        while (true) {
            if (sc.hasNextInt()) {
                quantity = sc.nextInt();
                sc.nextLine();
                break;
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                sc.nextLine();
            }
        }

        System.out.print("Please enter the price (RM): ");
        double price = 0;
        while (true) {
            if (sc.hasNextDouble()) {
                price = sc.nextDouble();
                sc.nextLine();
                break;
            } else {
                System.out.println("Invalid input. Please enter a numeric value.");
                sc.nextLine();
            }
        }

        System.out.print("Please enter the item number: ");
        int itemNumber = 0;
        while (true) {
            if (sc.hasNextInt()) {
                itemNumber = sc.nextInt();
                sc.nextLine();
                break;
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                sc.nextLine();
            }
        }

        products[slot] = new WashingMachine(String.valueOf(itemNumber), name, quantity, price,
                cycleTypes, drumCapacity);
        System.out.println("Washing Machine added successfully.");
    }

    // Add product for refrigerator
    public static void addRefrigerator(Product[] products, Scanner sc, int slot) {
        sc.nextLine(); // clear input buffer

        System.out.print("Please enter the Refrigerator brand name: ");
        String name = sc.nextLine();

        System.out.print("Please enter the door design: ");
        String doorDesign = sc.nextLine();

        System.out.print("Please enter the color: ");
        String color = sc.nextLine();

        System.out.print("Please enter the capacity (in Litres): ");
        double capacity = 0;
        while (true) {
            if (sc.hasNextDouble()) {
                capacity = sc.nextDouble();
                sc.nextLine();
                break;
            } else {
                System.out.println("Invalid input. Please enter a numeric value.");
                sc.nextLine();
            }
        }

        System.out.print("Please enter the quantity available in stock: ");
        int quantity = 0;
        while (true) {
            if (sc.hasNextInt()) {
                quantity = sc.nextInt();
                sc.nextLine();
                break;
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                sc.nextLine();
            }
        }

        System.out.print("Please enter the price (RM): ");
        double price = 0;
        while (true) {
            if (sc.hasNextDouble()) {
                price = sc.nextDouble();
                sc.nextLine();
                break;
            } else {
                System.out.println("Invalid input. Please enter a numeric value.");
                sc.nextLine();
            }
        }

        System.out.print("Please enter the item number: ");
        int itemNumber = 0;
        while (true) {
            if (sc.hasNextInt()) {
                itemNumber = sc.nextInt();
                sc.nextLine();
                break;
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                sc.nextLine();
            }
        }

        products[slot] = new Refrigerator(String.valueOf(itemNumber), name, quantity, price,
                doorDesign, color, capacity);
        System.out.println("Refrigerator added successfully.");
    }

    // Add product for TV
    public static void addTV(Product[] products, Scanner sc, int slot) {
        sc.nextLine(); // clear input buffer

        System.out.print("Please enter the TV brand name: ");
        String name = sc.nextLine();

        System.out.print("Please enter the screen type: ");
        String screenType = sc.nextLine();

        System.out.print("Please enter the resolution: ");
        String resolution = sc.nextLine();

        System.out.print("Please enter the display size (inches): ");
        double displaySize = 0;
        while (true) {
            if (sc.hasNextDouble()) {
                displaySize = sc.nextDouble();
                sc.nextLine();
                break;
            } else {
                System.out.println("Invalid input. Please enter a numeric value.");
                sc.nextLine();
            }
        }

        System.out.print("Please enter the quantity available in stock: ");
        int quantity = 0;
        while (true) {
            if (sc.hasNextInt()) {
                quantity = sc.nextInt();
                sc.nextLine();
                break;
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                sc.nextLine();
            }
        }

        System.out.print("Please enter the price (RM): ");
        double price = 0;
        while (true) {
            if (sc.hasNextDouble()) {
                price = sc.nextDouble();
                sc.nextLine();
                break;
            } else {
                System.out.println("Invalid input. Please enter a numeric value.");
                sc.nextLine();
            }
        }

        System.out.print("Please enter the item number: ");
        int itemNumber = 0;
        while (true) {
            if (sc.hasNextInt()) {
                itemNumber = sc.nextInt();
                sc.nextLine();
                break;
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                sc.nextLine();
            }
        }

        products[slot] = new TV(String.valueOf(itemNumber), name, quantity, price,
                screenType, resolution, displaySize);
        System.out.println("TV added successfully.");
    }

    /**
     * Add stock to a selected product.
     */
    public static void addStock(Product[] products, Scanner scanner) {
        int index = displayProductsForUpdate(products, scanner);
        if (index != -1) {
            int amount = -1;
            while (amount < 0) {
                System.out.print("Enter quantity to add (0 or above): ");
                try {
                    amount = Integer.parseInt(scanner.nextLine());
                    if (amount < 0) {
                        System.out.println("Invalid amount. Must be 0 or more.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number.");
                }
            }
            products[index].add_quantity_available(amount);
        }
    }

    /**
     * Deduct stock from a selected product.
     */
    public static void deductStock(Product[] products, Scanner scanner) {
        int index = displayProductsForUpdate(products, scanner);
        if (index != -1) {
            int amount = -1;
            while (amount < 0 || amount > products[index].getquantity_available()) {
                System.out.print("Enter quantity to deduct (0 to " + products[index].getquantity_available() + "): ");
                try {
                    amount = Integer.parseInt(scanner.nextLine());
                    if (amount < 0) {
                        System.out.println("Invalid amount. Must be 0 or more.");
                    } else if (amount > products[index].getquantity_available()) {
                        System.out.println("Deduction amount cannot be greater than current stock (" + products[index].getquantity_available() + ").");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number.");
                }
            }
            products[index].deduct_quantity_available(amount);
        }
    }

    /**
     * Set a product's status to discontinued (false).
     */
    public static void discontinueProduct(Product[] products, Scanner scanner) {
        int index = displayProductsForUpdate(products, scanner);
        if (index != -1) {
            products[index].setproduct_status(false);
            System.out.println("Product '" + products[index].getproduct_name() + "' has been discontinued.");
        }
    }

    /**
     * View the contents of the products array.
     */
    public static void viewProducts(Product[] products) {
        System.out.println("\n--- Current Inventory Status ---");
        for (Product product : products) {
            if (product != null) {
                System.out.println(product);
                System.out.println("--------------------------------");
            }
        }
    }

    /**
     * Save products array to a user-specific file.
     */
    public static void saveToFile(Product[] products, String userID) {
        String filename = "inventory_" + userID + ".txt";
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Product p : products) {
                if (p != null) {
                    StringBuilder sb = new StringBuilder();
                    if (p instanceof Refrigerator) {
                        Refrigerator r = (Refrigerator) p;
                        sb.append("REFRIGERATOR|")
                          .append(r.getitem_number()).append("|")
                          .append(r.getproduct_name()).append("|")
                          .append(r.getquantity_available()).append("|")
                          .append(r.getproduct_price()).append("|")
                          .append(r.getproduct_status()).append("|")
                          .append(r.getDoorDesign()).append("|")
                          .append(r.getColor()).append("|")
                          .append(r.getCapacity());
                    } else if (p instanceof TV) {
                        TV t = (TV) p;
                        sb.append("TV|")
                          .append(t.getitem_number()).append("|")
                          .append(t.getproduct_name()).append("|")
                          .append(t.getquantity_available()).append("|")
                          .append(t.getproduct_price()).append("|")
                          .append(t.getproduct_status()).append("|")
                          .append(t.getScreenType()).append("|")
                          .append(t.getResolution()).append("|")
                          .append(t.getDisplaySize());
                    } else if (p instanceof WashingMachine) {
                        WashingMachine w = (WashingMachine) p;
                        sb.append("WASHINGMACHINE|")
                          .append(w.getitem_number()).append("|")
                          .append(w.getproduct_name()).append("|")
                          .append(w.getquantity_available()).append("|")
                          .append(w.getproduct_price()).append("|")
                          .append(w.getproduct_status()).append("|")
                          .append(w.getCycleTypes()).append("|")
                          .append(w.getDrumCapacity());
                    }
                    writer.println(sb.toString());
                }
            }
        } catch (IOException e) {
            System.out.println("Error saving to file: " + e.getMessage());
        }
    }

    /**
     * Load products from a user-specific file.
     */
    public static ArrayList<Product> loadFromFile(String userID) {
        ArrayList<Product> loadedProducts = new ArrayList<>();
        String filename = "inventory_" + userID + ".txt";
        File file = new File(filename);
        if (!file.exists()) return loadedProducts;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length < 6) continue;

                String type = parts[0];
                String itemNum = parts[1];
                String name = parts[2];
                int qty = Integer.parseInt(parts[3]);
                double price = Double.parseDouble(parts[4]);
                boolean status = Boolean.parseBoolean(parts[5]);

                Product p = null;
                if (type.equals("REFRIGERATOR") && parts.length == 9) {
                    p = new Refrigerator(itemNum, name, qty, price, parts[6], parts[7], Double.parseDouble(parts[8]));
                } else if (type.equals("TV") && parts.length == 9) {
                    p = new TV(itemNum, name, qty, price, parts[6], parts[7], Double.parseDouble(parts[8]));
                } else if (type.equals("WASHINGMACHINE") && parts.length == 8) {
                    p = new WashingMachine(itemNum, name, qty, price, parts[6], Double.parseDouble(parts[7]));
                }

                if (p != null) {
                    p.setproduct_status(status);
                    loadedProducts.add(p);
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading from file: " + e.getMessage());
        }
        return loadedProducts;
    }
}
