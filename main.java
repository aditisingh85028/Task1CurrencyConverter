import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class CurrencyConverter extends JFrame implements ActionListener {
    JTextField amountField, resultField;
    JComboBox<String> fromBox, toBox;
    JButton convertBtn;
    String[] currencies = {"INR", "USD", "EUR", "GBP", "JPY", "AUD"};
    CurrencyConverter() {
        setTitle("Currency Converter");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Font font = new Font("Segoe UI", Font.BOLD, 14);
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(new Color(240, 248, 255));
        JLabel amountLabel = new JLabel("Enter Amount:");
        amountLabel.setFont(font);
        amountField = new JTextField();
        amountField.setFont(font);
        JLabel fromLabel = new JLabel("From:");
        fromLabel.setFont(font);
        fromBox = new JComboBox<>(currencies);
        fromBox.setFont(font);
        JLabel toLabel = new JLabel("To:");
        toLabel.setFont(font);
        toBox = new JComboBox<>(currencies);
        toBox.setFont(font);
        JLabel resultLabel = new JLabel("Converted Amount:");
        resultLabel.setFont(font);
        resultField = new JTextField();
        resultField.setFont(font);
        resultField.setEditable(false);
        resultField.setBackground(Color.WHITE);
        convertBtn = new JButton("Convert");
        convertBtn.setFont(font);
        convertBtn.setBackground(new Color(70, 130, 180));
        convertBtn.setForeground(Color.WHITE);
        convertBtn.addActionListener(this);
        panel.add(amountLabel);
        panel.add(amountField);
        panel.add(fromLabel);
        panel.add(fromBox);
        panel.add(toLabel);
        panel.add(toBox);
        panel.add(resultLabel);
        panel.add(resultField);
        panel.add(new JLabel());
        panel.add(convertBtn);
        add(panel);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        double amount = Double.parseDouble(amountField.getText());
        String from = fromBox.getSelectedItem().toString();
        String to = toBox.getSelectedItem().toString();
        double rate = switch (from) {
            case "USD" -> 83.0;
            case "EUR" -> 90.0;
            case "GBP" -> 105.0;
            case "JPY" -> 0.56;
            case "AUD" -> 55.0;
            default -> 1.0; // INR
        };
        double targetRate = switch (to) {
            case "USD" -> 83.0;
            case "EUR" -> 90.0;
            case "GBP" -> 105.0;
            case "JPY" -> 0.56;
            case "AUD" -> 55.0;
            default -> 1.0;
        };
        double result = (amount * rate) / targetRate;
        resultField.setText(String.format("%.2f", result));
    }
    public static void main(String[] args) {
        new CurrencyConverter();
    }
}
