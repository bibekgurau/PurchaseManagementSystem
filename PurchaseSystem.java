import java.io.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class PurchaseSystem {

    //Lists
    private List<Supplier> suppliers = new ArrayList<>();
    private List<Order> orders = new ArrayList<>();
    private List<Payment> payments = new ArrayList<>();

    //DUPLICATE CHECK
    public boolean supplierExists(int id) {
        return suppliers.stream().anyMatch(s -> s.getSupplierId() == id);
    }

    public boolean orderExists(int id) {
        return orders.stream().anyMatch(o -> o.getOrderId() == id);
    }

    //ADD METHODS
    public void addSupplier(Supplier s) {
        if (supplierExists(s.getSupplierId())) {
            System.out.println("Error: Supplier ID exists.");
            return;
        }
        suppliers.add(s);
        saveSuppliers();
        System.out.println("Supplier added.");
    }

    public void addOrder(Order o) {
        if (orderExists(o.getOrderId())) {
            System.out.println("Error: Order ID exists.");
            return;
        }
        Supplier sup = suppliers.stream()
                .filter(s -> s.getSupplierId() == o.getSupplierId())
                .findFirst()
                .orElse(null);
        if (sup == null) {
            System.out.println("Error: Supplier does not exist.");
            return;
        }
        orders.add(o);
        saveOrders();
        System.out.println("Order added.");
    }

    public void addPayment(Payment p) {
        boolean orderExists = orders.stream().anyMatch(o -> o.getOrderId() == p.getOrderId());
        if (!orderExists) {
            System.out.println("Error: Order ID does not exist.");
            return;
        }
        payments.add(p);
        savePayments();
        System.out.println("Payment recorded.");
    }

    // METHODS
    public void showAllSuppliers() {
        System.out.println("\n--- All Suppliers ---");
        suppliers.forEach(Supplier::display);
    }

    public void showAllOrders() {
        System.out.println("\n--- All Orders ---");
        orders.forEach(Order::display);
    }

    public void showPaymentsForOrder(int orderId) {
        System.out.println("\n--- Payments for Order ID: " + orderId + " ---");
        List<Payment> matched = payments.stream()
                .filter(p -> p.getOrderId() == orderId)
                .collect(Collectors.toList());
        if (matched.isEmpty()) System.out.println("No payments found.");
        else matched.forEach(Payment::display);
    }

    public void showOrdersForSupplier(int supplierId) {
        System.out.println("\n--- Orders for Supplier ID: " + supplierId + " ---");
        List<Order> matched = orders.stream()
                .filter(o -> o.getSupplierId() == supplierId)
                .collect(Collectors.toList());
        if (matched.isEmpty()) System.out.println("No orders found for this supplier.");
        else matched.forEach(Order::display);
    }

    //SEARCH
    public void searchSupplier(int id) {
        Optional<Supplier> s = suppliers.stream()
                .filter(sup -> sup.getSupplierId() == id)
                .findFirst();

        if (s.isPresent()) {
            s.get().display(); // instance method called on object
        } else {
            System.out.println("Supplier not found.");
        }
    }

    // SORT & FILTER
    public void showOrdersByDate(LocalDate date) {
        System.out.println("\n--- Orders on " + date + " ---");
        List<Order> matched = orders.stream()
                .filter(o -> o.getDate().equals(date))
                .collect(Collectors.toList());
        if (matched.isEmpty()) System.out.println("No orders on this date.");
        else matched.forEach(Order::display);
    }

    public void sortOrdersByDate() {
        System.out.println("\n--- Orders Sorted by Date ---");
        orders.stream()
                .sorted((a, b) -> a.getDate().compareTo(b.getDate()))
                .forEach(Order::display);
    }

    //DELETE
    public void deleteSupplier(int id) {
        if (suppliers.removeIf(s -> s.getSupplierId() == id)) {
            saveSuppliers();
            System.out.println("Supplier deleted.");
        } else {
            System.out.println("Supplier not found.");
        }
    }

    public void deleteOrder(int id) {
        if (orders.removeIf(o -> o.getOrderId() == id)) {
            saveOrders();
            System.out.println("Order deleted.");
        } else {
            System.out.println("Order not found.");
        }
    }

    //UPDATE
    public void updateSupplier(int id, String name, String phone) {
        Supplier s = suppliers.stream().filter(x -> x.getSupplierId() == id).findFirst().orElse(null);
        if (s != null) {
            suppliers.remove(s);
            suppliers.add(new Supplier(id, name, phone));
            saveSuppliers();
            System.out.println("Supplier updated.");
        } else {
            System.out.println("Supplier not found.");
        }
    }

    public void updateOrder(int id, String item, int qty) {
        Order o = orders.stream().filter(x -> x.getOrderId() == id).findFirst().orElse(null);
        if (o != null) {
            orders.remove(o);
            orders.add(new Order(id, o.getSupplierId(), item, qty, o.getDate()));
            saveOrders();
            System.out.println("Order updated.");
        } else {
            System.out.println("Order not found.");
        }
    }

    //MARK RECEIVED
    public void markOrderReceived(int orderId) {
        Order o = orders.stream().filter(x -> x.getOrderId() == orderId).findFirst().orElse(null);
        if (o != null) {
            o.markReceived();
            saveOrders();
            System.out.println("Order marked as received.");
        } else {
            System.out.println("Order not found.");
        }
    }

    //FILE HANDLING
    public void saveSuppliers() {
        try (PrintWriter pw = new PrintWriter("suppliers.txt")) {
            suppliers.forEach(s -> pw.println(s.toFileString()));
        } catch (Exception e) {
            System.out.println("Error saving suppliers: " + e.getMessage());
        }
    }

    public void saveOrders() {
        try (PrintWriter pw = new PrintWriter("orders.txt")) {
            orders.forEach(o -> pw.println(o.toFileString()));
        } catch (Exception e) {
            System.out.println("Error saving orders: " + e.getMessage());
        }
    }

    public void savePayments() {
        try (PrintWriter pw = new PrintWriter("payments.txt")) {
            payments.forEach(p -> pw.println(p.toFileString()));
        } catch (Exception e) {
            System.out.println("Error saving payments: " + e.getMessage());
        }
    }

    //LOAD DATA
    public void loadAll() {
        loadSuppliers();
        loadOrders();
        loadPayments();
    }

    private void loadSuppliers() {
        File f = new File("suppliers.txt");
        if (!f.exists()) return;
        try (Scanner sc = new Scanner(f)) {
            while (sc.hasNextLine()) {
                Supplier s = Supplier.fromFileString(sc.nextLine());
                if (s != null) suppliers.add(s);
            }
        } catch (Exception e) {
            System.out.println("Error loading suppliers: " + e.getMessage());
        }
    }

    private void loadOrders() {
        File f = new File("orders.txt");
        if (!f.exists()) return;
        try (Scanner sc = new Scanner(f)) {
            while (sc.hasNextLine()) {
                Order o = Order.fromFileString(sc.nextLine());
                if (o != null) orders.add(o);
            }
        } catch (Exception e) {
            System.out.println("Error loading orders: " + e.getMessage());
        }
    }

    private void loadPayments() {
        File f = new File("payments.txt");
        if (!f.exists()) return;
        try (Scanner sc = new Scanner(f)) {
            while (sc.hasNextLine()) {
                Payment p = Payment.fromFileString(sc.nextLine());
                if (p != null) payments.add(p);
            }
        } catch (Exception e) {
            System.out.println("Error loading payments: " + e.getMessage());
        }
    }
}