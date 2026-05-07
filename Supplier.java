public class Supplier {
    private int supplierId;
    private String name;
    private String phone;

    public Supplier(int supplierId, String name, String phone) {
        if (supplierId <= 0) throw new IllegalArgumentException("Supplier ID must be > 0.");
        this.supplierId = supplierId;
        this.name = name;
        this.phone = phone;
    }

    public int getSupplierId() { return supplierId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name cannot be empty.");
        this.name = name;
    }

    public void setPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) throw new IllegalArgumentException("Phone cannot be empty.");
        this.phone = phone;
    }

    public String toFileString() {
        return supplierId + "," + name + "," + phone;
    }

    public static Supplier fromFileString(String line) {
        String[] parts = line.split(",");
        if (parts.length != 3) return null;
        return new Supplier(Integer.parseInt(parts[0]), parts[1], parts[2]);
    }

    public void display() {
        System.out.println("ID: " + supplierId + " | Name: " + name + " | Phone: " + phone);
    }
}