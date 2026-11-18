import javax.swing.*;
import java.io.FileWriter;
import java.io.IOException;

public class ProductAppGUI extends JFrame {
    private JTextField txtCustomer, txtPrice;
    private JComboBox<String> cboProduct;

    public ProductAppGUI() {
        setTitle("Product App");
        setSize(350, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblCustomer = new JLabel("Customer Name:"); lblCustomer.setBounds(20,20,120,25); add(lblCustomer);
        txtCustomer = new JTextField("Joe Bloggs"); txtCustomer.setBounds(150,20,160,25); add(txtCustomer);

        JLabel lblProduct = new JLabel("Select Product:"); lblProduct.setBounds(20,60,120,25); add(lblProduct);
        cboProduct = new JComboBox<>(new String[]{"Cozy Nights Monarch","Restonic Barbados","Sealy Phuket"});
        cboProduct.setBounds(150,60,160,25); add(cboProduct);

        JLabel lblPrice = new JLabel("Enter Price:"); lblPrice.setBounds(20,100,120,25); add(lblPrice);
        txtPrice = new JTextField("3500"); txtPrice.setBounds(150,100,160,25); add(txtPrice);

        JButton btnProcess = new JButton("PROCESS"); btnProcess.setBounds(110,150,130,40); add(btnProcess);

        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenuItem exit = new JMenuItem("Exit");
        file.add(exit);
        JMenu tools = new JMenu("Tools");
        JMenuItem mProcess = new JMenuItem("Process");
        JMenuItem mClear = new JMenuItem("Clear");
        tools.add(mProcess); tools.add(mClear);
        bar.add(file); bar.add(tools);
        setJMenuBar(bar);

        exit.addActionListener(e -> System.exit(0));
        btnProcess.addActionListener(e -> processSale());
        mProcess.addActionListener(e -> processSale());
        mClear.addActionListener(e -> {
            txtCustomer.setText("");
            txtPrice.setText("");
            cboProduct.setSelectedIndex(0);
        });
    }

    private void processSale() {
        try {
            String customer = txtCustomer.getText();
            String product = (String) cboProduct.getSelectedItem();
            double price = Double.parseDouble(txtPrice.getText());

            ProductCalculations calc = new ProductCalculations(price);

            String message = "Customer Name: " + customer + "\n"
                    + "Product: " + product + "\n"
                    + "VAT: R " + calc.GetVat() + "\n"
                    + "COMMISSION: R " + calc.GetCommission() + "\n"
                    + "TOTAL: R " + calc.GetTotal();
            JOptionPane.showMessageDialog(this, message);

            String dataLog = "DATA LOG\n"
                    + "************************************\n"
                    + "Customer Name: " + customer + "\n"
                    + "Product: " + product + "\n"
                    + "VAT: R " + calc.GetVat() + "\n"
                    + "COMMISSION: R " + calc.GetCommission() + "\n"
                    + "TOTAL: R " + calc.GetTotal() + "\n"
                    + "************************************\n";
            try (FileWriter fw = new FileWriter("data.txt")) {
                fw.write(dataLog);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid price.");
        }
    }

    public static void main(String[] args) {
        new ProductAppGUI().setVisible(true);
    }
}