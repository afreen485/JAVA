import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator {
    JFrame frame;
    JTextField textField;
    JButton[] buttons = new JButton[10];
    JButton addButton, subtractButton, equalsButton;

    public Calculator() {
        createGUI();
    }

    public void createGUI() {
        frame = new JFrame("Calculator");
        frame.setSize(200, 200);

        textField = new JTextField();
        frame.add(textField, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4));

        for (int i = 0; i < 10; i++) {
            buttons[i] = new JButton(String.valueOf(i));
            buttons[i].addActionListener(new ButtonListener());
            panel.add(buttons[i]);
        }

        addButton = new JButton("+");
        addButton.addActionListener(new ButtonListener());
        panel.add(addButton);

        subtractButton = new JButton("-");
        subtractButton.addActionListener(new ButtonListener());
        panel.add(subtractButton);

        equalsButton = new JButton("=");
        equalsButton.addActionListener(new ButtonListener());
        panel.add(equalsButton);

        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    class ButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            for (int i = 0; i < 10; i++) {
                if (e.getSource() == buttons[i]) {
                    textField.setText(textField.getText() + i);
                }
            }

            if (e.getSource() == addButton) {
                textField.setText(textField.getText() + "+");
            }

            if (e.getSource() == subtractButton) {
                textField.setText(textField.getText() + "-");
            }

            if (e.getSource() == equalsButton) {
                String expression = textField.getText();
                int result = eval(expression);
                textField.setText(String.valueOf(result));
            }
        }
    }

    public int eval(String expression) {
        int num1 = Integer.parseInt(expression.substring(0, expression.indexOf("+")));
        int num2 = Integer.parseInt(expression.substring(expression.indexOf("+") + 1));
        return num1 + num2;
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
