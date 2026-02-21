import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculatorGUI {

    private JFrame frame;
    private JTextField textField;
    private String currentText = "";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                CalculatorGUI window = new CalculatorGUI();
                window.frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public CalculatorGUI() {
        frame = new JFrame("Calculator");
        frame.setBounds(100, 100, 400, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(new BorderLayout());

        textField = new JTextField();
        frame.getContentPane().add(textField, BorderLayout.NORTH);
        textField.setColumns(10);

        // Create the panel for the buttons
        JPanel panel = new JPanel();
        frame.getContentPane().add(panel, BorderLayout.CENTER);
        panel.setLayout(new GridLayout(4, 4, 10, 10));

        // Define the buttons for digits and operations
        String[] buttonLabels = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+"
        };

        // Create and add the buttons to the panel
        for (String label : buttonLabels) {
            JButton button = new JButton(label);
            button.setFont(new Font("Arial", Font.PLAIN, 24));
            button.addActionListener(new ButtonClickListener());
            panel.add(button);
        }
    }

    // Button click listener class
    private class ButtonClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JButton sourceButton = (JButton) e.getSource();
            String command = sourceButton.getText();

            // Handle different button actions
            if (command.equals("=")) {
                // Evaluate the expression when "=" is clicked
                try {
                    double result = evaluateExpression(currentText);
                    textField.setText(String.valueOf(result));
                    currentText = String.valueOf(result);
                } catch (Exception ex) {
                    textField.setText("Error");
                    currentText = "";
                }
            } else if (command.equals("C")) {
                // Clear the text field
                currentText = "";
                textField.setText(currentText);
            } else {
                // Append the pressed button's text to the current input
                currentText += command;
                textField.setText(currentText);
            }
        }

        // Method to evaluate the mathematical expression
        private double evaluateExpression(String expression) {
            // This method uses the JavaScript engine to evaluate the expression
            try {
                javax.script.ScriptEngine engine = new javax.script.ScriptEngineManager().getEngineByName("JavaScript");
                return (Double) engine.eval(expression);
            } catch (Exception ex) {
                throw new IllegalArgumentException("Invalid expression");
            }
        }
    }
}
