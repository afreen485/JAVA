import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;

public class FactorialApplet extends Applet implements ActionListener 
{
    TextField input, output;
    Button computer;

    public void init() 
    {
        input = new TextField(5);
        output = new TextField(20);
        output.setEditable(false);
        computer = new Button("Computer");

        add(input);
        add(computer);
        add(output);

        computer.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) 
    {
        int num = Integer.parseInt(input.getText());
        int fact = 1;
        for (int i = 1; i <= num; i++) 
  	{
            fact *= i;
        }
        output.setText(String.valueOf(fact));
    }
}
