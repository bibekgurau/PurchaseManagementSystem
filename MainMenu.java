import java.time.LocalDate;
import java.util.Scanner;

public class MainMenu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PurchaseSystem system = new PurchaseSystem();
        system.loadAll(); // Load all data from files

        boolean exit = false;

        while (!exit) {
            System.out.println("\n*** PURCHASE MANAGEMENT SYSTEM ***");
            System.out.println("1. Add Supplier");
            System.out.println("2. View All Suppliers");
            System.out.println("3. Add Order");
            System.out.println("4. View All Orders");
            System.out.println("5. Record Payment");
            System.out.println("6. Show Payments for an Order");
            System.out.println("7. Search Supplier");
            System.out.println("8. Sort Orders by Date");
            System.out.println("9. Delete Supplier");
            System.out.println("10. Delete Order");
            System.out.println("11. Update Supplier");
            System.out.println("12. Mark Order Received");
            System.out.println("0. Exit");

            int choice = InputHelper.getMenuChoice(sc, 0, 12);

            switch (choice) {
                case 1:
                    addSupplier(sc, system);
                    break;
                case 2:
                    system.showAllSuppliers();
                    break;
                case 3:
                    addOrder(sc, system);
                    break;
                case 4:
                    system.showAllOrders();
                    break;
                case 5:
                    recordPayment(sc, system);
                    break;
                case 6:
                    int orderId = InputHelper.getPositiveInt(sc, "Enter Order ID: ");
                    system.showPaymentsForOrder(orderId);
                    break;
                case 7:
                    int supId = InputHelper.getPositiveInt(sc, "Enter Supplier ID to search: ");
                    system.searchSupplier(supId);
                    break;
                case 8:
                    system.sortOrdersByDate();
                    break;
                case 9:
                    int delSupId = InputHelper.getPositiveInt(sc, "Enter Supplier ID to delete: ");
                    system.deleteSupplier(delSupId);
                    break;
                case 10:
                    int delOrderId = InputHelper.getPositiveInt(sc, "Enter Order ID to delete: ");
                    system.deleteOrder(delOrderId);
                    break;
                case 11:
                    int updSupId = InputHelper.getPositiveInt(sc, "Enter Supplier ID to update: ");
                    String name = InputHelper.getNonEmptyString(sc, "Enter new name: ");
                    String phone = InputHelper.getNonEmptyString(sc, "Enter new phone: ");
                    system.updateSupplier(updSupId, name, phone);
                    break;
                case 12:
                    int recOrderId = InputHelper.getPositiveInt(sc, "Enter Order ID to mark received: ");
                    system.markOrderReceived(recOrderId);
                    break;
                case 0:
                    exit = true;
                    System.out.println("Exiting system...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }

    // Helper Methods

    private static void addSupplier(Scanner sc, PurchaseSystem system) {
        int id = InputHelper.getPositiveInt(sc, "Enter Supplier ID: ");
        String name = InputHelper.getNonEmptyString(sc, "Enter Supplier Name: ");
        String phone = InputHelper.getNonEmptyString(sc, "Enter Supplier Phone: ");
        try {
            Supplier s = new Supplier(id, name, phone);
            system.addSupplier(s);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void addOrder(Scanner sc, PurchaseSystem system) {
        int orderId = InputHelper.getPositiveInt(sc, "Enter Order ID: ");
        int supId = InputHelper.getPositiveInt(sc, "Enter Supplier ID: ");
        String item = InputHelper.getNonEmptyString(sc, "Enter Item Name: ");
        int qty = InputHelper.getPositiveInt(sc, "Enter Quantity: ");
        LocalDate date = LocalDate.now();
        try {
            Order o = new Order(orderId, supId, item, qty, date);
            system.addOrder(o);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void recordPayment(Scanner sc, PurchaseSystem system) {
        int paymentId = InputHelper.getPositiveInt(sc, "Enter Payment ID: ");
        int orderId = InputHelper.getPositiveInt(sc, "Enter Order ID: ");
        double amount = InputHelper.getPositiveDouble(sc, "Enter Amount: ");
        LocalDate date = LocalDate.now();
        try {
            Payment p = new Payment(paymentId, orderId, amount, date);
            system.addPayment(p);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}