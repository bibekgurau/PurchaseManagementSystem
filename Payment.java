import java.time.LocalDate;

public class Payment {
    private int paymentId;
    private int orderId;
    private double amount;
    private LocalDate date;

    public Payment(int paymentId, int orderId, double amount, LocalDate date) {
        if (paymentId <= 0 || orderId <= 0 || amount <= 0)
            throw new IllegalArgumentException("IDs and amount must be > 0");
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.amount = amount;
        this.date = date;
    }

    public int getOrderId() { return orderId; }

    public String toFileString() {
        return paymentId + "," + orderId + "," + amount + "," + date;
    }

    public static Payment fromFileString(String line) {
        String[] parts = line.split(",");
        if (parts.length != 4) return null;
        return new Payment(
                Integer.parseInt(parts[0]),
                Integer.parseInt(parts[1]),
                Double.parseDouble(parts[2]),
                LocalDate.parse(parts[3])
        );
    }

    public void display() {
        System.out.println("PaymentID: " + paymentId + " | OrderID: " + orderId + " | Amount: £" + amount + " | Date: " + date);
    }
}