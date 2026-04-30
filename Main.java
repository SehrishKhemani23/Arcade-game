import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);

        // Load the background image
        ImageIcon backgroundImageIcon = new ImageIcon("C:/Users/naveed/IdeaProjects/Arcade2/bg-images flappy/background.jpg");
        Image backgroundImage = backgroundImageIcon.getImage();

        // Create a JLabel to display the background image
        JLabel backgroundLabel = new JLabel(new ImageIcon(backgroundImage));
        backgroundLabel.setLayout(new BorderLayout());

        // Create a panel for the buttons and text field
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        buttonPanel.setOpaque(false); // Make the panel transparent

        // Add components to the button panel
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(5, 5, 5, 5); // Add padding

        JTextField nameField = new JTextField(10);
        buttonPanel.add(nameField, gbc);

        gbc.gridy++;
        JButton gameButton1 = new JButton("Tic-tac-toe");
        gameButton1.addActionListener(e -> {
            String playerName = nameField.getText();
            if (playerName.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter your name before starting the game!");
            } else {
                JOptionPane.showMessageDialog(frame, "Starting Tic-tac-toe game for " + playerName + "!");
                TicTacToe t = new TicTacToe();
            }
        });
        buttonPanel.add(gameButton1, gbc);

        gbc.gridy++;
        JButton gameButton2 = new JButton("Pacman");
        gameButton2.addActionListener(e -> {
            String playerName = nameField.getText();
            if (playerName.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter your name before starting the game!");
            } else {
                JOptionPane.showMessageDialog(frame, "Starting Pacman game for " + playerName + "!");
                EventQueue.invokeLater(() -> {
                    var game = new com.PacmanGame.MyPacmanGame();
                    game.setVisible(true);
                });
            }
        });
        buttonPanel.add(gameButton2, gbc);

        gbc.gridy++;
        // Add the Snake game button
        JButton gameButton3 = new JButton("Snake");
        gameButton3.addActionListener(e -> {
            String playerName = nameField.getText();
            if (playerName.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter your name before starting the game!");
            } else {
                JOptionPane.showMessageDialog(frame, "Starting Snake game for " + playerName + "!");
               // new Snake();
                GameFrame gameFrame = new GameFrame();
            }
        });
        buttonPanel.add(gameButton3, gbc);

        // Add the button panel to the background label
        backgroundLabel.add(buttonPanel, BorderLayout.CENTER);

        // Add the background label to the frame
        frame.add(backgroundLabel);

        frame.setVisible(true);
    }
}
