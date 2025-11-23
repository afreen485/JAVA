import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class RockPaperScissors extends JFrame {

    private JButton rockButton;
    private JButton paperButton;
    private JButton scissorsButton;
    private JLabel resultLabel;
    private JLabel scoreLabel;
    private int userScore = 0;
    private int computerScore = 0;

    public RockPaperScissors() {
        createGUI();
    }

    private void createGUI() {
        setLayout(new FlowLayout());

        rockButton = new JButton("Rock");
        paperButton = new JButton("Paper");
        scissorsButton = new JButton("Scissors");

        rockButton.addActionListener(new RockButtonListener());
        paperButton.addActionListener(new PaperButtonListener());
        scissorsButton.addActionListener(new ScissorsButtonListener());

        resultLabel = new JLabel("Result: ");
        scoreLabel = new JLabel("Score - You: 0, Computer: 0");

        add(rockButton);
        add(paperButton);
        add(scissorsButton);
        add(resultLabel);
        add(scoreLabel);

        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private class RockButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            playGame("Rock");
        }
    }

    private class PaperButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            playGame("Paper");
        }
    }

    private class ScissorsButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            playGame("Scissors");
        }
    }

    private void playGame(String userChoice) {
        String[] choices = {"Rock", "Paper", "Scissors"};
        Random random = new Random();
        String computerChoice = choices[random.nextInt(3)];

        String result = "";
        if (userChoice.equals(computerChoice)) {
            result = "It's a tie!";
        } else if ((userChoice.equals("Rock") && computerChoice.equals("Scissors")) ||
                (userChoice.equals("Paper") && computerChoice.equals("Rock")) ||
                (userChoice.equals("Scissors") && computerChoice.equals("Paper"))) {
            result = "You win!";
            userScore++;
        } else {
            result = "Computer wins!";
            computerScore++;
        }

        resultLabel.setText("Result: " + result);
        scoreLabel.setText("Score - You: " + userScore + ", Computer: " + computerScore);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new RockPaperScissors();
            }
        });
    }
}
