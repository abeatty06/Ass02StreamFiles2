import java.io.Serializable;

public class Product implements Serializable {
    private String name;
    private String description;
    private String ID;
    private double cost;

    // Fixed lengths
    public static final int NAME_LEN = 35;
    public static final int DESC_LEN = 75;
    public static final int ID_LEN = 6;

    public Product(String name, String description, String ID, double cost) {
        this.name = name;
        this.description = description;
        this.ID = ID;
        this.cost = cost;
    }

    // Pads a string to fixed length
    public static String pad(String s, int length) {
        if (s.length() > length)
            return s.substring(0, length);
        StringBuilder sb = new StringBuilder(s);
        while (sb.length() < length)
            sb.append(" ");
        return sb.toString();
    }

    // Trims padded fields
    public static String trim(String s) {
        return s.trim();
    }

    // Converts this product into a fixed-width record
    public String toFixedRecord() {
        return pad(name, NAME_LEN)
                + pad(description, DESC_LEN)
                + pad(ID, ID_LEN)
                + String.format("%-10.2f", cost);
    }

    // Reads a product from a fixed-width record
    public static Product fromFixedRecord(String rec) {
        String name = trim(rec.substring(0, NAME_LEN));
        String desc = trim(rec.substring(NAME_LEN, NAME_LEN + DESC_LEN));
        String id = trim(rec.substring(NAME_LEN + DESC_LEN, NAME_LEN + DESC_LEN + ID_LEN));
        double cost = Double.parseDouble(rec.substring(NAME_LEN + DESC_LEN + ID_LEN).trim());
        return new Product(name, desc, id, cost);
    }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | $%.2f", name, description, ID, cost);
    }
}
