package restaurant;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class MenuDialog extends JDialog {
    private JComboBox<String> categoryComboBox;
    private JComboBox<MenuItem> itemComboBox;
    private JSpinner quantitySpinner;
    private JButton addToOrderButton;
    private JButton closeButton;
    private MenuDialogListener listener;

    public MenuDialog(JFrame parent, Map<String, List<MenuItem>> categorizedMenu, MenuDialogListener listener) {
        super(parent, "Select Item", true);
        this.listener = listener;
        setLayout(new BorderLayout());
        setSize(400, 300);
        setLocationRelativeTo(parent);

        categoryComboBox = new JComboBox<>(categorizedMenu.keySet().toArray(new String[0]));
        itemComboBox = new JComboBox<>();
        quantitySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        addToOrderButton = new JButton("Add to Order");
        closeButton = new JButton("Close");

        categoryComboBox.addActionListener(e -> updateMenuItems(categorizedMenu));

        updateMenuItems(categorizedMenu);

        JPanel selectionPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        selectionPanel.add(new JLabel("Category:"));
        selectionPanel.add(categoryComboBox);
        selectionPanel.add(new JLabel("Menu Item:"));
        selectionPanel.add(itemComboBox);
        selectionPanel.add(new JLabel("Quantity:"));
        selectionPanel.add(quantitySpinner);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(addToOrderButton);
        buttonPanel.add(closeButton);

        add(selectionPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);


        addToOrderButton.addActionListener(e -> {
            MenuItem selectedItem = (MenuItem) itemComboBox.getSelectedItem();
            int quantity = (int) quantitySpinner.getValue();

            if (selectedItem != null && quantity > 0) {
                listener.onItemAdded(selectedItem, quantity);
            }
        });

        closeButton.addActionListener(e -> dispose());
    }

    private void updateMenuItems(Map<String, List<MenuItem>> categorizedMenu) {
        String selectedCategory = (String) categoryComboBox.getSelectedItem();
        itemComboBox.removeAllItems();
        if (selectedCategory != null) {
            for (MenuItem item : categorizedMenu.get(selectedCategory)) {
                itemComboBox.addItem(item);
            }
        }
    }

    public interface MenuDialogListener {
        void onItemAdded(MenuItem item, int quantity);
    }
}
