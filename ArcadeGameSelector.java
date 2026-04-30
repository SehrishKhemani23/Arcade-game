//import java.awt.*;
//import java.awt.event.*;
//import javax.swing.*;
//import java.io.*;
//
//public class ArcadeGameSelector extends JFrame implements ActionListener {
//    private JTextField nameField;
//    private JComboBox<String> gameComboBox;
//    private JButton playButton;
//
//    public ArcadeGameSelector() {
//        setTitle("Arcade Game Selector");
//        setSize(300, 400);
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        setLocationRelativeTo(null);
//
//        JPanel panel = new JPanel();
//        panel.setLayout(new GridLayout(3, 2));
//
//        JLabel nameLabel = new JLabel("Name:");
//        nameLabel.setBackground(Color.BLACK);
//        nameLabel.setForeground(Color.WHITE);
//        nameLabel.setOpaque(true);
//        panel.add(nameLabel);
//
//        nameField = new JTextField();
//        panel.add(nameField);
//
//        JLabel gameLabel = new JLabel("Select Game:");
//        gameLabel.setBackground(Color.BLACK);
//        gameLabel.setForeground(Color.WHITE);
//        gameLabel.setOpaque(true);
//        panel.add(gameLabel);
//
//        String[] games = {"Pacman", "Tic Tac Toe", "Flappy Bird"};
//        gameComboBox = new JComboBox<>(games);
//        gameComboBox.setBackground(Color.WHITE);
//        gameComboBox.setForeground(Color.BLACK);
//        panel.add(gameComboBox);
//
//        playButton = new JButton("Play");
//        playButton.addActionListener(this);
//        playButton.setBackground(Color.BLACK);
//        playButton.setForeground(Color.WHITE);
//        panel.add(playButton);
//
//        panel.setBackground(Color.WHITE);
//        add(panel);
//    }
//
//    public void actionPerformed(ActionEvent e) {
//        String name = nameField.getText().trim();
//        if (name.isEmpty()) {
//            JOptionPane.showMessageDialog(this, "Please enter your name.");
//            return;
//        }
//
//        String selectedGame = (String) gameComboBox.getSelectedItem();
//        if (selectedGame == null) {
//            JOptionPane.showMessageDialog(this, "Please select a game.");
//            return;
//        }
//
//        try (FileWriter writer = new FileWriter("player_games.txt", true)) {
//            writer.write(name + " wants to play " + selectedGame + "\n");
//            JOptionPane.showMessageDialog(this, "Game selection recorded successfully.");
//        } catch (IOException ex) {
//            JOptionPane.showMessageDialog(this, "Error writing to file: " + ex.getMessage());
//        }
//    }
//
//
//}
