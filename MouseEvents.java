import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MouseEvents extends JPanel 
{
    private String eventName = "";

    public MouseEvents() 
    {
        addMouseListener(new MouseAdapter() 
        {
            public void mousePressed(MouseEvent e) 
            {
                eventName = "Mouse Pressed";
                repaint();
            }

            public void mouseReleased(MouseEvent e) {
                eventName = "Mouse Released";
                repaint();
            }

            public void mouseClicked(MouseEvent e) {
                eventName = "Mouse Clicked";
                repaint();
            }

            public void mouseEntered(MouseEvent e) {
                eventName = "Mouse Entered";
                repaint();
            }

            public void mouseExited(MouseEvent e) {
                eventName = "Mouse Exited";
                repaint();
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() 
        {
            public void mouseDragged(MouseEvent e) {
                eventName = "Mouse Dragged";
                repaint();
            }

            public void mouseMoved(MouseEvent e) {
                eventName = "Mouse Moved";
                repaint();
            }
        });
    }

    public void paintComponent(Graphics g) 
    {
        super.paintComponent(g);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        int x = getWidth() / 2 - 100;
        int y = getHeight() / 2;
        g.drawString(eventName, x, y);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Mouse Events");
        frame.add(new MouseEvents());
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}


/*This modified code uses the paintComponent method to draw the mouse event name at the center of the page. 
The eventName variable is used to store the current mouse event name, and the repaint method is called to update 
the display whenever a mouse event occurs.*/