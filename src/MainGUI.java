import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.text.*;

public class MainGUI extends JFrame implements ActionListener {

    JTextField custIdField, custNameField;
    JTextField prodIdField, prodNameField, priceField;
    JTextField orderIdField, qtyField;

    JTextPane outputPane;
    JScrollPane scrollPane;

    Customer customer;
    Product product;
    Order order;

    JButton addCustomer, addProduct, createOrder, invoiceBtn, paymentBtn, clearBtn;

    public MainGUI() {

        setTitle("Order-To-Cash System");
        setSize(1100, 650);
        setLayout(new BorderLayout());

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {}

        // 🎨 Colors
        Color blue = new Color(37, 99, 235);
        Color green = new Color(34, 197, 94);
        Color purple = new Color(139, 92, 246);
        Color orange = new Color(249, 115, 22);
        Color lightBg = new Color(248, 250, 252);

        // 🔷 Header
        JPanel header = new JPanel();
        header.setBackground(blue);
        JLabel title = new JLabel("Order-To-Cash System");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        header.add(title);
        add(header, BorderLayout.NORTH);

        // 🔲 Main Panel
        JPanel mainPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        mainPanel.setBackground(lightBg);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ===== Customer Panel =====
        JPanel customerPanel = createCard("1. Customer Details");
        custIdField = new JTextField(10);
        custNameField = new JTextField(10);

        addCustomer = new JButton("Add Customer");
        styleButton(addCustomer, blue);

        customerPanel.add(new JLabel("Customer ID:"));
        customerPanel.add(custIdField);
        customerPanel.add(new JLabel("Customer Name:"));
        customerPanel.add(custNameField);
        customerPanel.add(addCustomer);

        // ===== Product Panel =====
        JPanel productPanel = createCard("2. Product Details");
        prodIdField = new JTextField(10);
        prodNameField = new JTextField(10);
        priceField = new JTextField(10);

        addProduct = new JButton("Add Product");
        styleButton(addProduct, green);

        productPanel.add(new JLabel("Product ID:"));
        productPanel.add(prodIdField);
        productPanel.add(new JLabel("Product Name:"));
        productPanel.add(prodNameField);
        productPanel.add(new JLabel("Price:"));
        productPanel.add(priceField);
        productPanel.add(addProduct);

        // ===== Order Panel =====
        JPanel orderPanel = createCard("3. Order Details");
        orderIdField = new JTextField(10);
        qtyField = new JTextField(10);

        createOrder = new JButton("Create Order");
        styleButton(createOrder, purple);

        orderPanel.add(new JLabel("Order ID:"));
        orderPanel.add(orderIdField);
        orderPanel.add(new JLabel("Quantity:"));
        orderPanel.add(qtyField);
        orderPanel.add(createOrder);

        // ===== Invoice Panel =====
        JPanel invoicePanel = createCard("4. Generate Invoice");
        invoiceBtn = new JButton("Generate Invoice");
        styleButton(invoiceBtn, orange);
        invoicePanel.add(invoiceBtn);

        // ===== Payment Panel =====
        JPanel paymentPanel = createCard("5. Make Payment");
        paymentBtn = new JButton("Make Payment");
        styleButton(paymentBtn, new Color(14,165,233));
        paymentPanel.add(paymentBtn);

        mainPanel.add(customerPanel);
        mainPanel.add(productPanel);
        mainPanel.add(orderPanel);
        mainPanel.add(invoicePanel);
        mainPanel.add(paymentPanel);

        add(mainPanel, BorderLayout.CENTER);

        // 📜 Activity Log Panel
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setPreferredSize(new Dimension(320, 0));
        rightPanel.setBorder(BorderFactory.createTitledBorder("Activity Log"));

        outputPane = new JTextPane();
        outputPane.setEditable(false);
        outputPane.setFont(new Font("Consolas", Font.PLAIN, 12));

        scrollPane = new JScrollPane(outputPane);

        // Clear Button
        clearBtn = new JButton("Clear Log");
        styleButton(clearBtn, new Color(220, 38, 38));

        JPanel topRight = new JPanel(new BorderLayout());
        topRight.add(clearBtn, BorderLayout.EAST);

        rightPanel.add(topRight, BorderLayout.NORTH);
        rightPanel.add(scrollPane, BorderLayout.CENTER);

        add(rightPanel, BorderLayout.EAST);

        // Events
        addCustomer.addActionListener(this);
        addProduct.addActionListener(this);
        createOrder.addActionListener(this);
        invoiceBtn.addActionListener(this);
        paymentBtn.addActionListener(this);
        clearBtn.addActionListener(this);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    // 🎨 Card Panel
    JPanel createCard(String title) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        panel.setBorder(BorderFactory.createTitledBorder(title));
        panel.setBackground(Color.WHITE);
        return panel;
    }

    // 🎨 Button Styling
    void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
    }

    // 🧠 LOG FUNCTION (COLORED + TIMESTAMP)
    void log(String message, Color color) {
        try {
            StyledDocument doc = outputPane.getStyledDocument();
            var style = outputPane.addStyle("style", null);

            StyleConstants.setForeground(style, color);

            String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            doc.insertString(doc.getLength(), "[" + time + "] " + message + "\n\n", style);

            // Auto-scroll
            outputPane.setCaretPosition(doc.getLength());

        } catch (Exception e) {}
    }

    // ⚙️ EVENTS
    public void actionPerformed(ActionEvent e) {

        try {
            if (e.getSource() == addCustomer) {
                int id = Integer.parseInt(custIdField.getText());
                String name = custNameField.getText();
                customer = new Customer(id, name);
                log("Customer Added: " + name, new Color(34,197,94));
            }

            else if (e.getSource() == addProduct) {
                int id = Integer.parseInt(prodIdField.getText());
                String name = prodNameField.getText();
                double price = Double.parseDouble(priceField.getText());
                product = new Product(id, name, price);
                log("Product Added: " + name, new Color(34,197,94));
            }

            else if (e.getSource() == createOrder) {
                int oid = Integer.parseInt(orderIdField.getText());
                int qty = Integer.parseInt(qtyField.getText());
                order = new Order(oid, customer, product, qty);
                log("Order Created | Total = " + order.total, new Color(59,130,246));
            }

            else if (e.getSource() == invoiceBtn) {
                Invoice inv = new Invoice(1000 + order.orderId, order);
                log("Invoice Generated: " + inv.generate(), new Color(249,115,22));
            }

            else if (e.getSource() == paymentBtn) {
                Payment pay = new Payment(2000 + order.orderId, order.total);
                log("Payment Successful", new Color(34, 197, 94));
            }

            else if (e.getSource() == clearBtn) {
                outputPane.setText("");
            }

        } catch (Exception ex) {
            log("Error: Fill all fields correctly!", Color.RED);
        }
    }

    public static void main(String[] args) {
        new MainGUI();
    }
}