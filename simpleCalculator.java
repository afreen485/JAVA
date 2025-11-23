import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class simpleCalculator 
{
    public static void main(String[] args) {
        // Create the main frame
        JFrame frame = new JFrame("Simple Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 400);

        // Create a text field for displaying the input and result
        JTextField textField = new JTextField();
        textField.setHorizontalAlignment(JTextField.RIGHT);
        textField.setEditable(false);
        frame.add(textField, BorderLayout.NORTH);

        // Create a panel for the buttons
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4));

        // Define the button labels
        String[] buttons = {
            "7", "8", "9", "/", 
            "4", "5", "6", "*", 
            "1", "2", "3", "-", 
            "0", "C", "=", "+"
        };

        // Add buttons to the panel
        for (String label : buttons) {
            JButton button = new JButton(label);
            panel.add(button);

            // Add functionality to the buttons
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String command = e.getActionCommand();

                    // Handle clear button
                    if (command.equals("C")) {
                        textField.setText("");
                    }
                    // Handle equals button
                    else if (command.equals("=")) {
                        try {
                            String result = evaluate(textField.getText());
                            textField.setText(result);
                        } catch (Exception ex) {
                            textField.setText("Error");
                        }
                    }
                    // Handle all other buttons
                    else {
                        textField.setText(textField.getText() + command);
                    }
                }
            });
        }

        // Add the panel to the frame
        frame.add(panel);

        // Make the frame visible
        frame.setVisible(true);
    }

    // Method to evaluate arithmetic expressions manually
    private static String evaluate(String expression) throws Exception {
        try {
            // Split the input by operators and perform basic arithmetic
            String[] tokens = expression.split("(?<=[-+/])|(?=[-+/])");
            double result = Double.parseDouble(tokens[0]);

            for (int i = 1; i < tokens.length; i += 2) {
                String operator = tokens[i];
                double nextOperand = Double.parseDouble(tokens[i + 1]);

                switch (operator) {
                    case "+":
                        result += nextOperand;
                        break;
                    case "-":
                        result -= nextOperand;
                        break;
                    case "*":
                        result *= nextOperand;
                        break;
                    case "/":
                        if (nextOperand == 0) {
                            throw new ArithmeticException("Division by zero");
                        }
                        result /= nextOperand;
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid operator");
                }
            }
            return String.valueOf(result);
        } catch (Exception e) {
            throw new Exception("Invalid Expression");
        }
    }
}