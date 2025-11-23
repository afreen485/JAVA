import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DivisionCalculator 
{
    JFrame frame;
    JTextField num1Field, num2Field, resultField;

    public DivisionCalculator() {
        createGUI();
    }

    public void createGUI() {
        frame = new JFrame("Division Calculator");
        frame.setSize(300, 200);
        frame.setLayout(new FlowLayout());

        JLabel num1Label = new JLabel("Num1:");
        num1Field = new JTextField(10);

        JLabel num2Label = new JLabel("Num2:");
        num2Field = new JTextField(10);

        JLabel resultLabel = new JLabel("Result:");
        resultField = new JTextField(10);
        resultField.setEditable(false);

        JButton divideButton = new JButton("Divide");
        divideButton.addActionListener(new ButtonListener());

        frame.add(num1Label);
        frame.add(num1Field);
        frame.add(num2Label);
        frame.add(num2Field);
        frame.add(resultLabel);
        frame.add(resultField);
        frame.add(divideButton);

        frame.setVisible(true);
    }

    class ButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                int num1 = Integer.parseInt(num1Field.getText());
                int num2 = Integer.parseInt(num2Field.getText());
                int result = num1 / num2;
                resultField.setText(String.valueOf(result));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input. Please enter integers only.");
            } catch (ArithmeticException ex) {
                JOptionPane.showMessageDialog(frame, "Cannot divide by zero.");
            }
        }
    }

    public static void main(String[] args) {
        new DivisionCalculator();
    }
}

/*This program creates a simple GUI with two text fields for input, a button to perform the division, and 
a text field to display the result. When the button is clicked, the program attempts to parse the input as 
integers and perform the division. If the input is invalid or if the division by zero occurs, the program 
displays an error message using JOptionPane.*/