import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TrafficLight {
    JFrame frame;
    JRadioButton redButton, yellowButton, greenButton;
    ButtonGroup group;
    JLabel messageLabel;

    public TrafficLight() {
        createGUI();
    }

    public void createGUI() {
        frame = new JFrame("Traffic Light");
        frame.setSize(200, 200);
        frame.setLayout(new BorderLayout());

        messageLabel = new JLabel("");
        messageLabel.setFont(new Font("Arial", Font.BOLD, 24));
        frame.add(messageLabel, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1));

        redButton = new JRadioButton("Red");
        redButton.addActionListener(new ButtonListener());
        redButton.setBackground(Color.RED);

        yellowButton = new JRadioButton("Yellow");
        yellowButton.addActionListener(new ButtonListener());
        yellowButton.setBackground(Color.YELLOW);

        greenButton = new JRadioButton("Green");
        greenButton.addActionListener(new ButtonListener());
        greenButton.setBackground(Color.GREEN);

        group = new ButtonGroup();
        group.add(redButton);
        group.add(yellowButton);
        group.add(greenButton);

        panel.add(redButton);
        panel.add(yellowButton);
        panel.add(greenButton);

        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    class ButtonListener implements ActionListener 
    {
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == redButton) {
                messageLabel.setText("STOP");
                messageLabel.setForeground(Color.RED);
            } else if (e.getSource() == yellowButton) {
                messageLabel.setText("READY");
                messageLabel.setForeground(Color.YELLOW);
            } else if (e.getSource() == greenButton) {
                messageLabel.setText("GO");
                messageLabel.setForeground(Color.GREEN);
            }
        }
    }

    public static void main(String[] args) {
        new TrafficLight();
    }
}


/*This modified code adds colors to the radio buttons and the message label. The setBackground method is used to set 
the background color of the radio buttons, and the setForeground method is used to set the text color of the message label.*/