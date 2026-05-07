import java.time.LocalDate;

public class Order {
    private int orderId;
    private int supplierId;
    private String item;
    private int quantity;
    private LocalDate date;
    private boolean received;

    public Order(int orderId, int supplierId, String item, int quantity, LocalDate date) {
        if (orderId <= 0 || supplierId <= 0 || quantity <= 0)
            throw new IllegalArgumentException("IDs and quantity must be > 0");
        this.orderId = orderId;
        this.supplierId = supplierId;
        this.item = item;
        this.quantity = quantity;
        this.date = date;
        this.received = false;
    }

    public int getOrderId() { return orderId; }
    public int getSupplierId() { return supplierId; }
    public LocalDate getDate() { return date; }

    public void markReceived() { received = true; }

    public String toFileString() {
        return orderId + "," + supplierId + "," + item + "," + quantity + "," + date + "," + received;
    }

    public static Order fromFileString(String line) {
        String[] parts = line.split(",");
        if (parts.length < 5) return null;
        Order o = new Order(
                Integer.parseInt(parts[0]),
                Integer.parseInt(parts[1]),
                parts[2],
                Integer.parseInt(parts[3]),
                LocalDate.parse(parts[4])
        );
        if (parts.length == 6) o.received = Boolean.parseBoolean(parts[5]);
        return o;
    }

    public void display() {
        System.out.println("OrderID: " + orderId + " | SupplierID: " + supplierId + " | Item: " + item +
                " | Qty: " + quantity + " | Date: " + date + " | Received: " + received);
    }
}