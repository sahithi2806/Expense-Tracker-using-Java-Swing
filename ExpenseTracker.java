
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Expense {

    private String category;
    private double amount;

    public Expense(String category, double amount) {
        this.category = category;
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }
}

class ExpenseManager {

    private ArrayList<Expense> expenses;

    public ExpenseManager() {
        expenses = new ArrayList<>();
    }

    public void addExpense(Expense expense) {
        expenses.add(expense);
    }

    public ArrayList<Expense> getExpenses() {
        return expenses;
    }

    public double getTotalExpense() {
        double total = 0;
        for (Expense e : expenses) {
            total += e.getAmount();
        }
        return total;
    }
}

class ExpenseTrackerUI extends JFrame {

    private JComboBox<String> categoryComboBox;
    private JTextField amountField;
    private JButton addButton;
    private JButton deleteButton;
    private JTable expenseTable;
    private DefaultTableModel tableModel;
    private JLabel totalLabel;
    private ExpenseManager expenseManager;

    public ExpenseTrackerUI() {
        expenseManager = new ExpenseManager();
        buildUI();
    }

    private void buildUI() {
        setTitle("💰 Expense Tracker");
        setSize(650, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(245, 245, 250));

        mainPanel.add(buildTitlePanel(), BorderLayout.NORTH);
        mainPanel.add(buildInputPanel(), BorderLayout.CENTER);
        mainPanel.add(buildTablePanel(), BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private JPanel buildTitlePanel() {
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(63, 81, 181));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));

        JLabel titleLabel = new JLabel("Expense Tracker", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(Color.WHITE);

        titlePanel.add(titleLabel);
        return titlePanel;
    }

    private JPanel buildInputPanel() {
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBackground(new Color(245, 245, 250));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add New Expense"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        // Category label
        gbc.gridx = 0;
        gbc.gridy = 0;
        inputPanel.add(new JLabel("Category:"), gbc);

        // Category dropdown
        String[] categories = {"Food", "Travel", "Shopping", "Other"};
        categoryComboBox = new JComboBox<>(categories);
        categoryComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        inputPanel.add(categoryComboBox, gbc);

        // Amount label
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        inputPanel.add(new JLabel("Amount (₹):"), gbc);

        // Amount field
        amountField = new JTextField();
        amountField.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        inputPanel.add(amountField, gbc);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        buttonPanel.setBackground(new Color(245, 245, 250));

        addButton = new JButton("Add Expense");
        addButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        addButton.setBackground(new Color(63, 81, 181));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addButton.setPreferredSize(new Dimension(160, 40));
        addButton.setHorizontalAlignment(SwingConstants.CENTER);

        deleteButton = new JButton("Delete ");
        deleteButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        deleteButton.setBackground(new Color(200, 60, 60));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);
        deleteButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        deleteButton.setPreferredSize(new Dimension(160, 40));
        deleteButton.setHorizontalAlignment(SwingConstants.CENTER);

        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.CENTER;
        inputPanel.add(buttonPanel, gbc);

        addButton.addActionListener(e -> handleAddExpense());
        deleteButton.addActionListener(e -> handleDeleteExpense());

        return inputPanel;
    }

    private JPanel buildTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout(5, 5));
        tablePanel.setBackground(new Color(245, 245, 250));

        String[] columnNames = {"#", "Category", "Amount (₹)"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        expenseTable = new JTable(tableModel);
        expenseTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        expenseTable.setRowHeight(26);
        expenseTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        expenseTable.getTableHeader().setBackground(new Color(200, 200, 230));
        expenseTable.setSelectionBackground(new Color(197, 202, 233));

        expenseTable.setFillsViewportHeight(true);
        expenseTable.setShowGrid(true);
        expenseTable.setGridColor(new Color(220, 220, 220));

        JScrollPane scrollPane = new JScrollPane(expenseTable);
        scrollPane.setPreferredSize(new Dimension(580, 200));

        totalLabel = new JLabel("Total Expenses: ₹0.00");
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        totalLabel.setForeground(new Color(63, 81, 181));

        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        totalPanel.setBackground(new Color(245, 245, 250));
        totalPanel.add(totalLabel);

        tablePanel.add(scrollPane, BorderLayout.CENTER);
        tablePanel.add(totalPanel, BorderLayout.SOUTH);
        return tablePanel;
    }

    private void handleAddExpense() {
        String category = (String) categoryComboBox.getSelectedItem();
        String amountText = amountField.getText().trim();
        if (amountText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an amount.");
            return;
        }
        double amount;
        try {
            amount = Double.parseDouble(amountText);
            if (amount <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid positive number.");
            return;
        }
        Expense newExpense = new Expense(category, amount);
        expenseManager.addExpense(newExpense);
        int rowNumber = expenseManager.getExpenses().size();
        tableModel.addRow(new Object[]{
            rowNumber,
            category,
            String.format("%.2f", amount)
        });
        double t = expenseManager.getTotalExpense();
        totalLabel.setText(String.format("Total Expenses: ₹%.2f", t));
        amountField.setText("");
        amountField.requestFocus();
    }

    private void handleDeleteExpense() {
        int selectedRow = expenseTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select an expense to delete.");
            return;
        }
        expenseManager.getExpenses().remove(selectedRow);
        tableModel.removeRow(selectedRow);
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            tableModel.setValueAt(i + 1, i, 0);
        }
        double total = expenseManager.getTotalExpense();
        totalLabel.setText(String.format("Total Expenses: ₹%.2f", total));
    }

    public class ExpenseTracker {

        public static void main(String[] args) {
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    new ExpenseTrackerUI();
                }
            });
        }
    }
}
