import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.io.RandomAccessFile;

public class RandProductMaker extends JFrame {

    private JTextField nameField, descField, idField, costField, countField;
    private RandomAccessFile raf;
    private int recordCount = 0;

    // Each record is fixed width
    public static final int RECORD_SIZE =
            Product.NAME_LEN +
                    Product.DESC_LEN +
                    Product.ID_LEN +
                    10; // cost field padded to 10 chars

    public RandProductMaker() {
        super("Random Access Product Maker");

        try {
            raf = new RandomAccessFile("RandProducts.dat", "rw");
            recordCount = (int) (raf.length() / RECORD_SIZE);
        } catch (IOException e) {
            e.printStackTrace();
        }

        setLayout(new GridLayout(6, 2));

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Description:"));
        descField = new JTextField();
        add(descField);

        add(new JLabel("ID:"));
        idField = new JTextField();
        add(idField);

        add(new JLabel("Cost:"));
        costField = new JTextField();
        add(costField);

        add(new JLabel("Record Count:"));
        countField = new JTextField(String.valueOf(recordCount));
        countField.setEditable(false);
        add(countField);

        JButton addBtn = new JButton("Add Record");
        addBtn.addActionListener(this::addRecord);
        add(addBtn);

        JButton quitBtn = new JButton("Quit");
        quitBtn.addActionListener(e -> System.exit(0));
        add(quitBtn);

        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void addRecord(ActionEvent e) {
        try {
            String name = nameField.getText().trim();
            String desc = descField.getText().trim();
            String id = idField.getText().trim();
            double cost = Double.parseDouble(costField.getText().trim());

            if (name.isEmpty() || desc.isEmpty() || id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields required.");
                return;
            }

            Product p = new Product(name, desc, id, cost);
            String rec = p.toFixedRecord();

            raf.seek(recordCount * RECORD_SIZE);
            raf.write(rec.getBytes());

            recordCount++;
            countField.setText(String.valueOf(recordCount));

            nameField.setText("");
            descField.setText("");
            idField.setText("");
            costField.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new RandProductMaker();
    }
}
