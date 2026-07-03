import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class BillingGUI extends JFrame {

    // Card Layout
    private CardLayout cardLayout;
    private JPanel cardPanel;

    // Progress Label
    private JLabel stepLabel;

    // User Data
    private JTextField txtName;
    private JTextField txtConsumerNo;
    private JTextField txtUnits;
    private JComboBox<String> cmbLoad;

    // Bill Output
    private JTextArea billArea;

    // Store values
    private String consumerName = "";
    private String consumerNumber = "";
    private double units = 0;
    private int load = 1;

    public BillingGUI() {

        setTitle("⚡Electricity Tariff Slab Billing Calculator");

        setSize(900, 650);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(240,248,255));

        setLayout(new BorderLayout());

        createHeader();

        createCards();

        setVisible(true);
    }

    private void createHeader() {

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(new Color(25,118,210));

        header.setBorder(new EmptyBorder(15,20,15,20));

        JLabel title = new JLabel("Electricity Tariff Slab Billing Calculator");

        title.setForeground(Color.WHITE);

        title.setFont(new Font("Segoe UI", Font.BOLD, 28));

        stepLabel = new JLabel("Step 1 of 6");

        stepLabel.setForeground(Color.WHITE);

        stepLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));

        header.add(title, BorderLayout.WEST);

        header.add(stepLabel, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

    }

    private void createCards() {

        cardLayout = new CardLayout();

        cardPanel = new JPanel(cardLayout);

        cardPanel.add(createWelcomePage(), "welcome");

        cardPanel.add(createNamePage(), "name");

        cardPanel.add(createConsumerPage(), "consumer");

        cardPanel.add(createUnitsPage(), "units");

        cardPanel.add(createLoadPage(), "load");

        cardPanel.add(createBillPage(), "bill");

        add(cardPanel, BorderLayout.CENTER);

    }

    // ============================
    // Welcome Page
    // ============================

    private JPanel createWelcomePage() {

        JPanel panel = new JPanel();

        panel.setBackground(Color.WHITE);

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.setBorder(new EmptyBorder(60,60,60,60));

        JLabel icon = new JLabel("⚡");

        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN,80));

        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel heading = new JLabel("Welcome");

        heading.setFont(new Font("Segoe UI",Font.BOLD,32));

        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sub = new JLabel("State Electricity Board Billing System");

        sub.setFont(new Font("Segoe UI",Font.PLAIN,20));

        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton start = new JButton("Start");

        start.setFont(new Font("Segoe UI",Font.BOLD,20));

        start.setPreferredSize(new Dimension(180,45));

        start.setAlignmentX(Component.CENTER_ALIGNMENT);

        start.addActionListener(e->{

            stepLabel.setText("Step 2 of 6");

            cardLayout.show(cardPanel,"name");

        });

        panel.add(icon);

        panel.add(Box.createVerticalStrut(20));

        panel.add(heading);

        panel.add(Box.createVerticalStrut(15));

        panel.add(sub);

        panel.add(Box.createVerticalStrut(50));

        panel.add(start);

        return panel;

    }

    // ============================
    // Consumer Name Page
    // ============================

    private JPanel createNamePage(){

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(Color.WHITE);

        JPanel center = new JPanel();

        center.setBackground(Color.WHITE);

        center.setLayout(new BoxLayout(center,BoxLayout.Y_AXIS));

        center.setBorder(new EmptyBorder(60,100,60,100));

        JLabel lbl = new JLabel("Enter Consumer Name");

        lbl.setFont(new Font("Segoe UI",Font.BOLD,26));

        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);

        txtName = new JTextField();

        txtName.setMaximumSize(new Dimension(400,40));

        txtName.setFont(new Font("Segoe UI",Font.PLAIN,20));

        JButton next = new JButton("Next ➜");

        next.setFont(new Font("Segoe UI",Font.BOLD,18));

        next.setAlignmentX(Component.CENTER_ALIGNMENT);

        next.addActionListener(e->{

            if(txtName.getText().trim().isEmpty()){

                JOptionPane.showMessageDialog(this,
                        "Consumer Name cannot be empty");

                return;

            }

            consumerName = txtName.getText();

            stepLabel.setText("Step 3 of 6");

            cardLayout.show(cardPanel,"consumer");

        });

        center.add(lbl);

        center.add(Box.createVerticalStrut(30));

        center.add(txtName);

        center.add(Box.createVerticalStrut(40));

        center.add(next);

        panel.add(center,BorderLayout.CENTER);

        return panel;

    }
    // ============================
    // Consumer Number Page
    // ============================

    private JPanel createConsumerPage() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        JPanel center = new JPanel();
        center.setBackground(Color.WHITE);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBorder(new EmptyBorder(60, 100, 60, 100));

        JLabel lbl = new JLabel("Enter Consumer Number");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);

        txtConsumerNo = new JTextField();
        txtConsumerNo.setMaximumSize(new Dimension(400, 40));
        txtConsumerNo.setFont(new Font("Segoe UI", Font.PLAIN, 20));

        JPanel buttons = new JPanel(new FlowLayout());
        buttons.setBackground(Color.WHITE);

        JButton back = new JButton("← Back");
        JButton next = new JButton("Next ➜");

        back.setFont(new Font("Segoe UI", Font.BOLD, 16));
        next.setFont(new Font("Segoe UI", Font.BOLD, 16));

        back.addActionListener(e -> {
            stepLabel.setText("Step 2 of 6");
            cardLayout.show(cardPanel, "name");
        });

        next.addActionListener(e -> {

            if (txtConsumerNo.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Consumer Number cannot be empty");
                return;
            }

            consumerNumber = txtConsumerNo.getText();

            stepLabel.setText("Step 4 of 6");
            cardLayout.show(cardPanel, "units");
        });

        buttons.add(back);
        buttons.add(next);

        center.add(lbl);
        center.add(Box.createVerticalStrut(30));
        center.add(txtConsumerNo);
        center.add(Box.createVerticalStrut(40));
        center.add(buttons);

        panel.add(center, BorderLayout.CENTER);

        return panel;
    }

    // ============================
    // Units Page
    // ============================

    private JPanel createUnitsPage() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        JPanel center = new JPanel();
        center.setBackground(Color.WHITE);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBorder(new EmptyBorder(60, 100, 60, 100));

        JLabel lbl = new JLabel("Enter Units Consumed");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);

        txtUnits = new JTextField();
        txtUnits.setMaximumSize(new Dimension(400, 40));
        txtUnits.setFont(new Font("Segoe UI", Font.PLAIN, 20));

        JPanel buttons = new JPanel(new FlowLayout());
        buttons.setBackground(Color.WHITE);

        JButton back = new JButton("← Back");
        JButton next = new JButton("Next ➜");

        back.setFont(new Font("Segoe UI", Font.BOLD, 16));
        next.setFont(new Font("Segoe UI", Font.BOLD, 16));

        back.addActionListener(e -> {
            stepLabel.setText("Step 3 of 6");
            cardLayout.show(cardPanel, "consumer");
        });

        next.addActionListener(e -> {

            try {

            	units = Double.parseDouble(txtUnits.getText());

            	if(units < 0)
            	    throw new NumberFormatException();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Units must be a positive number");

                return;
            }

            stepLabel.setText("Step 5 of 6");
            cardLayout.show(cardPanel, "load");
        });

        buttons.add(back);
        buttons.add(next);

        center.add(lbl);
        center.add(Box.createVerticalStrut(30));
        center.add(txtUnits);
        center.add(Box.createVerticalStrut(40));
        center.add(buttons);

        panel.add(center, BorderLayout.CENTER);

        return panel;
    }

    // ============================
    // Load Selection Page
    // ============================

    private JPanel createLoadPage() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        JPanel center = new JPanel();
        center.setBackground(Color.WHITE);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBorder(new EmptyBorder(60, 100, 60, 100));

        JLabel lbl = new JLabel("Select Sanctioned Load");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);

        cmbLoad = new JComboBox<>(new String[]{
                "1 KW",
                "2 KW",
                "3 KW",
                "4 KW",
                "5 KW"
        });

        cmbLoad.setMaximumSize(new Dimension(250, 40));
        cmbLoad.setFont(new Font("Segoe UI", Font.PLAIN, 18));

        JPanel buttons = new JPanel(new FlowLayout());
        buttons.setBackground(Color.WHITE);

        JButton back = new JButton("← Back");
        JButton calculate = new JButton("Calculate Bill");

        back.setFont(new Font("Segoe UI", Font.BOLD, 16));
        calculate.setFont(new Font("Segoe UI", Font.BOLD, 16));

        back.addActionListener(e -> {

            stepLabel.setText("Step 4 of 6");
            cardLayout.show(cardPanel, "units");

        });

        calculate.addActionListener(e -> {

            load = cmbLoad.getSelectedIndex() + 1;

            generateBill();

            stepLabel.setText("Step 6 of 6");

            cardLayout.show(cardPanel, "bill");

        });

        buttons.add(back);
        buttons.add(calculate);

        center.add(lbl);
        center.add(Box.createVerticalStrut(30));
        center.add(cmbLoad);
        center.add(Box.createVerticalStrut(40));
        center.add(buttons);

        panel.add(center, BorderLayout.CENTER);

        return panel;
    }
    // ============================
    // Bill Page
    // ============================

    private JPanel createBillPage() {

        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel heading = new JLabel("Electricity Bill Receipt", SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
        heading.setForeground(new Color(25, 118, 210));

        billArea = new JTextArea();
        billArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        billArea.setEditable(false);
        billArea.setMargin(new Insets(15, 15, 15, 15));

        JScrollPane scroll = new JScrollPane(billArea);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(Color.WHITE);

        JButton previous = new JButton("← Previous");
        JButton newBill = new JButton("New Bill");
        JButton exit = new JButton("Exit");

        previous.setFont(new Font("Segoe UI", Font.BOLD, 16));
        newBill.setFont(new Font("Segoe UI", Font.BOLD, 16));
        exit.setFont(new Font("Segoe UI", Font.BOLD, 16));

        previous.addActionListener(e -> {
            stepLabel.setText("Step 5 of 6");
            cardLayout.show(cardPanel, "load");
        });

        newBill.addActionListener(e -> resetApplication());

        exit.addActionListener(e -> {
            int option = JOptionPane.showConfirmDialog(
                    this,
                    "Do you really want to exit?",
                    "Exit",
                    JOptionPane.YES_NO_OPTION);

            if (option == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        buttonPanel.add(previous);
        buttonPanel.add(newBill);
        buttonPanel.add(exit);

        panel.add(heading, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    // ============================
    // Generate Bill
    // ============================

    private void generateBill() {

        Bill bill = BillCalculator.calculate(units, load);

        String billNo = "EB" + System.currentTimeMillis();

        String date = LocalDate.now().format(
                DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        String time = LocalTime.now().format(
                DateTimeFormatter.ofPattern("hh:mm a"));

        StringBuilder output = new StringBuilder();

        output.append("============================================\n");
        output.append("        ⚡ ELECTRICITY BILL RECEIPT ⚡\n");
        output.append("============================================\n\n");

        output.append("Bill Number : ").append(billNo).append("\n");
        output.append("Date        : ").append(date).append("\n");
        output.append("Time        : ").append(time).append("\n\n");

        output.append("👤Consumer Name   : ").append(consumerName).append("\n");
        output.append("📞Consumer Number : ").append(consumerNumber).append("\n");
        output.append("⚡Units Consumed : ").append(String.format("%.2f", units)).append("\n");
        output.append("Load            : ").append(load).append(" KW\n");

        output.append("\n--------------------------------------------\n");

        output.append(String.format("Energy Charge     : ₹ %.2f%n",
                bill.getEnergy()));

        output.append(String.format("Fixed Charge      : ₹ %.2f%n",
                bill.getFixed()));

        output.append(String.format("Fuel Surcharge    : ₹ %.2f%n",
                bill.getFuel()));

        output.append("--------------------------------------------\n");

        output.append(String.format("💵TOTAL BILL        : ₹ %.2f%n",
                bill.getTotal()));

        output.append("--------------------------------------------\n\n");

        output.append("Detailed Slab Breakdown\n");
        output.append("--------------------------------------------\n");

        output.append(bill.getBreakdown());

        output.append("\n============================================");

        billArea.setText(output.toString());

    }

    // ============================
    // Reset
    // ============================

    private void resetApplication() {

        txtName.setText("");
        txtConsumerNo.setText("");
        txtUnits.setText("");

        cmbLoad.setSelectedIndex(0);

        consumerName = "";
        consumerNumber = "";
        units = 0;
        load = 1;

        billArea.setText("");

        stepLabel.setText("Step 1 of 6");

        cardLayout.show(cardPanel, "welcome");

    }

}