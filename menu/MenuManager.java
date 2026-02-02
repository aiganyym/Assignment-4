package menu;

import database.ProductDAO;
import exception.InvalidInputException;
import model.Product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class MenuManager implements Menu {

    private final Scanner scanner = new Scanner(System.in);
    private final ProductDAO dao = new ProductDAO();

    @Override
    public void displayMenu() {
        System.out.println("\n--- PRODUCT MANAGEMENT (DB) ---");
        System.out.println("1. Add product (INSERT)");
        System.out.println("2. View all products (SELECT)");
        System.out.println("3. Update product by id (UPDATE)");
        System.out.println("4. Delete product by id (DELETE)");
        System.out.println("5. Search by name (ILIKE)");
        System.out.println("6. Search by price range (BETWEEN)");
        System.out.println("7. Search by min price (>=)");
        System.out.println("0. Exit");
        System.out.print("Choose option: ");
    }

    @Override
    public void run() {
        boolean running = true;

        while (running) {
            displayMenu();
            try {
                int choice = readInt();

                switch (choice) {
                    case 1 -> addProduct();
                    case 2 -> viewAll();
                    case 3 -> updateProduct();
                    case 4 -> deleteProduct();
                    case 5 -> searchByName();
                    case 6 -> searchByRange();
                    case 7 -> searchByMinPrice();
                    case 0 -> running = false;
                    default -> System.out.println("Invalid option");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a NUMBER!");
            } catch (InvalidInputException e) {
                System.out.println("Input Error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }

        scanner.close();
        System.out.println("Program finished.");
    }



    private void addProduct() throws InvalidInputException {
        System.out.print("Enter product name: ");
        String name = scanner.nextLine().trim();

        BigDecimal price = readBigDecimal("Enter price: ");
        int qty = readPositiveInt("Enter quantity: ");

        Product p = new Product(name, price, qty);

        boolean ok = dao.insertProduct(p);
        System.out.println(ok ? " Product inserted!" : " Insert failed!");
    }

    private void viewAll() {
        List<Product> list = dao.getAllProducts();
        System.out.println("\n--- ALL PRODUCTS ---");
        if (list.isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        for (Product p : list) {
            System.out.println(p);
        }
    }

    private void updateProduct() throws InvalidInputException {
        int id = readPositiveInt("Enter product id to update: ");

        System.out.print("Enter new name: ");
        String newName = scanner.nextLine().trim();

        BigDecimal newPrice = readBigDecimal("Enter new price: ");
        int newQty = readPositiveInt("Enter new quantity: ");

        boolean ok = dao.updateProduct(id, newName, newPrice, newQty);
        System.out.println(ok ? " Updated!" : " Not found / update failed!");
    }

    private void deleteProduct() throws InvalidInputException {
        int id = readPositiveInt("Enter product id to delete: ");
        System.out.print("Are you sure? (yes/no): ");
        String ans = scanner.nextLine().trim().toLowerCase();

        if (!ans.equals("yes")) {
            System.out.println("Cancelled.");
            return;
        }

        boolean ok = dao.deleteProduct(id);
        System.out.println(ok ? " Deleted!" : " Not found / delete failed!");
    }

    private void searchByName() {
        System.out.print("Enter name part: ");
        String part = scanner.nextLine().trim();

        List<Product> list = dao.searchByName(part);
        System.out.println("\n--- SEARCH RESULTS ---");
        if (list.isEmpty()) {
            System.out.println("(no matches)");
            return;
        }
        for (Product p : list) {
            System.out.println(p);
        }
    }

    private void searchByRange() throws InvalidInputException {
        BigDecimal min = readBigDecimal("Enter min price: ");
        BigDecimal max = readBigDecimal("Enter max price: ");
        if (max.compareTo(min) < 0) {
            throw new InvalidInputException("Max price must be >= min price");
        }

        List<Product> list = dao.searchByPriceRange(min, max);
        System.out.println("\n--- RANGE RESULTS ---");
        if (list.isEmpty()) {
            System.out.println("(no matches)");
            return;
        }
        for (Product p : list) {
            System.out.println(p);
        }
    }

    private void searchByMinPrice() throws InvalidInputException {
        BigDecimal min = readBigDecimal("Enter min price: ");

        List<Product> list = dao.searchByMinPrice(min);
        System.out.println("\n--- MIN PRICE RESULTS ---");
        if (list.isEmpty()) {
            System.out.println("(no matches)");
            return;
        }
        for (Product p : list) {
            System.out.println(p);
        }
    }



    private int readInt() {
        String s = scanner.nextLine().trim();
        return Integer.parseInt(s);
    }

    private int readPositiveInt(String prompt) throws InvalidInputException {
        System.out.print(prompt);
        int v = readInt();
        if (v <= 0) throw new InvalidInputException("Value must be > 0");
        return v;
    }

    private BigDecimal readBigDecimal(String prompt) throws InvalidInputException {
        System.out.print(prompt);
        String s = scanner.nextLine().trim();
        try {
            BigDecimal v = new BigDecimal(s);
            if (v.compareTo(BigDecimal.ZERO) < 0) {
                throw new InvalidInputException("Number cannot be negative");
            }
            return v;
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Please enter a valid decimal number");
        }
    }
}
