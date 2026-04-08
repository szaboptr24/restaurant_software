package restaurant;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class PaymentDialog extends JDialog {
    private JComboBox<String> paymentMethodComboBox;
    private JTextField tipsField;
    private JButton printBillButton;
    private JButton paymentDoneButton;
    private boolean billPrinted = false;

    public PaymentDialog(JFrame parent, Consumer<String> methodHandler, Consumer<Double> tipsHandler) {
        super(parent, "Payment", true);
        setSize(300, 300);
        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("Payment Method:"));
        paymentMethodComboBox = new JComboBox<>(new String[]{"Cash", "Card"});
        add(paymentMethodComboBox);

        printBillButton = new JButton("Print Bill");
        add(printBillButton);

        printBillButton.addActionListener(e -> {
            String method = (String) paymentMethodComboBox.getSelectedItem();
            methodHandler.accept(method);
            JOptionPane.showMessageDialog(this, "Bill printed. You can now add tips and complete the payment.");
            billPrinted = true;
        });

        add(new JLabel("Enter Tips:"));
        tipsField = new JTextField();
        tipsField.setEnabled(false);
        add(tipsField);

        paymentDoneButton = new JButton("Payment Done");
        paymentDoneButton.setEnabled(false);
        add(paymentDoneButton);

        paymentDoneButton.addActionListener(e -> {
            if (!billPrinted) {
                JOptionPane.showMessageDialog(this, "Please print the bill before completing the payment.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                double tips = Double.parseDouble(tipsField.getText());
                tipsHandler.accept(tips);
                JOptionPane.showMessageDialog(this, "Payment completed successfully!");
                dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid tip amount. Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        printBillButton.addActionListener(e -> {
            tipsField.setEnabled(true);
            paymentDoneButton.setEnabled(true);
        });

        setLocationRelativeTo(parent);
    }
}
