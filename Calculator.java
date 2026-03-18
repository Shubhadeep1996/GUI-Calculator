import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    private JTextField display;
    private double firstOperand = 0;
    private String operator = "";
    private boolean newInput = true;

    // Button labels layout
    private final String[] buttonLabels = {
        "CLR", "+/-", "%",  "÷",
        "7",   "8",   "9",  "×",
        "4",   "5",   "6",  "−",
        "1",   "2",   "3",  "+",
        "BIN", "0",   ".",  "="
    };

    public Calculator() {
        setTitle("Complex Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(30, 30, 30));

        // Display
        display = new JTextField("0");
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("SansSerif", Font.PLAIN, 36));
        display.setBackground(new Color(20, 20, 20));
        display.setForeground(Color.WHITE);
        display.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        display.setPreferredSize(new Dimension(360, 90));
        add(display, BorderLayout.NORTH);

        // Button grid
        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 8, 8));
        buttonPanel.setBackground(new Color(30, 30, 30));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        for (String label : buttonLabels) {
            JButton btn = new JButton(label);
            btn.setFont(new Font("SansSerif", Font.BOLD, 20));
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder());
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.addActionListener(this);
            styleButton(btn, label);
            buttonPanel.add(btn);
        }

        add(buttonPanel, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void styleButton(JButton btn, String label) {
        switch (label) {
            case "CLR":
            case "+/-":
            case "%":
                btn.setBackground(new Color(165, 165, 165));
                btn.setForeground(Color.BLACK);
                break;
            case "÷": case "×": case "−": case "+":
                btn.setBackground(new Color(255, 159, 10));
                btn.setForeground(Color.WHITE);
                break;
            case "=":
                btn.setBackground(new Color(255, 159, 10));
                btn.setForeground(Color.WHITE);
                break;
            case "BIN":
                btn.setBackground(new Color(50, 130, 220));
                btn.setForeground(Color.WHITE);
                break;
            default:
                btn.setBackground(new Color(58, 58, 58));
                btn.setForeground(Color.WHITE);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        try {
            switch (cmd) {
                case "CLR":
                    display.setText("0");
                    firstOperand = 0;
                    operator = "";
                    newInput = true;
                    break;

                case "+/-":
                    double negVal = Double.parseDouble(display.getText());
                    display.setText(formatNumber(-negVal));
                    break;

                case "%":
                    double pctVal = Double.parseDouble(display.getText());
                    display.setText(formatNumber(pctVal / 100));
                    newInput = true;
                    break;

                case "÷": case "×": case "−": case "+":
                    firstOperand = Double.parseDouble(display.getText());
                    operator = cmd;
                    newInput = true;
                    break;

                case "=":
                    if (!operator.isEmpty()) {
                        double secondOperand = Double.parseDouble(display.getText());
                        double result = calculate(firstOperand, secondOperand, operator);
                        display.setText(formatNumber(result));
                        operator = "";
                        newInput = true;
                    }
                    break;

                case ".":
                    if (newInput) {
                        display.setText("0.");
                        newInput = false;
                    } else if (!display.getText().contains(".")) {
                        display.setText(display.getText() + ".");
                    }
                    break;

                case "BIN":
                    double currentVal = Double.parseDouble(display.getText());
                    if (currentVal != Math.floor(currentVal) || Double.isInfinite(currentVal)) {
                        display.setText("INTEGER ONLY");
                    } else if (currentVal > Integer.MAX_VALUE || currentVal < Integer.MIN_VALUE) {
                        display.setText("OUT OF RANGE");
                    } else {
                        int intVal = (int) currentVal;
                        display.setText("BIN: " + Integer.toBinaryString(intVal));
                    }
                    newInput = true;
                    break;

                default:
                    // Digit pressed
                    if (newInput) {
                        display.setText(cmd);
                        newInput = false;
                    } else {
                        String current = display.getText();
                        if (current.equals("0")) {
                            display.setText(cmd);
                        } else {
                            display.setText(current + cmd);
                        }
                    }
            }
        } catch (ArithmeticException ex) {
            display.setText("MATH ERROR");
            resetState();
        } catch (NumberFormatException ex) {
            display.setText("INVALID INPUT");
            resetState();
        } catch (Exception ex) {
            display.setText("ERROR");
            resetState();
        }
    }

    private double calculate(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "−": return a - b;
            case "×": return a * b;
            case "÷":
                if (b == 0) throw new ArithmeticException("Division by zero");
                return a / b;
            default: return b;
        }
    }

    private String formatNumber(double value) {
        if (Double.isNaN(value))      return "NOT A NUMBER";
        if (Double.isInfinite(value)) return "INFINITY";
        // Show as integer if no fractional part
        if (value == Math.floor(value) && Math.abs(value) < 1e15) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }

    private void resetState() {
        firstOperand = 0;
        operator = "";
        newInput = true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Calculator::new);
    }
}
