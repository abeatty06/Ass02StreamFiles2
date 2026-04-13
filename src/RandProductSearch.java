import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.RandomAccessFile;

public class RandProductSearch extends JFrame {

    private JTextField searchField;
    private JTextArea resultsArea;

    public static final int RECORD_SIZE =
            Product.NAME_LEN +
                    Product.DESC_LEN +
                    Product.ID_LEN +
                    10;

    public RandProductSearch() {
        super("Random Access Product Search");

        setLayout(new BorderLayout());

        JPanel top = new JPanel(new GridLayout(1, 2));
        top.add(new JLabel("Search Name Contains:"));
        searchField = new JTextField();
        top.add(searchField);
        add(top, BorderLayout.NORTH);

        resultsArea = new JTextArea();
        add(new JScrollPane(resultsArea), BorderLayout.CENTER);

        JButton searchBtn = new JButton("Search");
        searchBtn.addActionListener(this::searchRecords);
        add(searchBtn, BorderLayout.SOUTH);

        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void searchRecords(ActionEvent e) {
        resultsArea.setText("");

        try (RandomAccessFile raf = new RandomAccessFile("RandProducts.dat", "r")) {

            long numRecords = raf.length() / RECORD_SIZE;
            String search = searchField.getText().trim().toLowerCase();

            for (int i = 0; i < numRecords; i++) {
                raf.seek(i * RECORD_SIZE);

                byte[] buffer = new byte[RECORD_SIZE];
                raf.read(buffer);

                String rec = new String(buffer);
                Product p = Product.fromFixedRecord(rec);

                if (p.toString().toLowerCase().contains(search)) {
                    resultsArea.append(p.toString() + "\n");
                }
            }

        } catch (Exception ex) {
            resultsArea.setText("Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new RandProductSearch();
    }
}
