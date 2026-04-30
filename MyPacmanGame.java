package com.PacmanGame;
import java.awt.EventQueue;
import javax.swing.JFrame;

public class MyPacmanGame extends JFrame {

    public MyPacmanGame() {
        initializeUI();
    }

    private void initializeUI() {
        add(new com.PacmanGame.MyGameBoard());

        setTitle("My Pacman Game");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(380, 420);
        setLocationRelativeTo(null);
    }
}


