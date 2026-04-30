import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;

public class TicTacToe implements ActionListener
{
    Random random = new Random();
    JFrame frame = new JFrame();
    JPanel  title_panel = new JPanel();
    JPanel bPanel = new JPanel();
    JLabel textfield = new JLabel ();
    JButton[] b = new JButton[9];
    boolean player1 ;
    boolean player2 ;


    TicTacToe()
    {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800,800);
        frame.getContentPane().setBackground(Color.black);
        frame.setLayout(new BorderLayout());


        textfield.setBackground(new Color(25,25,25));
        textfield.setForeground(new Color(25,255,0));
        textfield.setFont(new Font("Ink Free " , Font.BOLD , 75));
        textfield.setHorizontalAlignment(JLabel.CENTER);
        textfield.setText("Tic-Tac-Toe");
        textfield.setOpaque(true);

        title_panel.setLayout(new BorderLayout());
        title_panel.setBounds(0,0,800,100);
        title_panel.add(textfield);
        frame.add(title_panel,BorderLayout.NORTH);

        bPanel.setLayout(new GridLayout(3,3));
        bPanel.setBackground(new Color(150,150,150));

        for(int i = 0 ; i<9 ; i++)
        {
            b[i] = new JButton();
            bPanel.add(b[i]);
            b[i].setFont(new Font("Arial", Font.BOLD,120));
            b[i].setFocusable(false);
            b[i].addActionListener(this);
        }
        frame.add(bPanel);





        frame.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e)
    {
        for(int i = 0 ;i < 9 ; i++)
        {
            if(e.getSource()==b[i])
            {
                if(player1 )
                {
                    if(b[i].getText()=="")
                    {
                        b[i].setForeground(new Color(255,0,0));
                        b[i].setText("X");
                        player1=false ;
                        textfield.setText("O turn");
                        check();
                    }
                }

                else {
                    if(b[i].getText()=="")
                    {
                        b[i].setForeground(new Color(255,0,0));
                        b[i].setText("O");
                        player1=true ;
                        textfield.setText("X turn");
                        check();
                    }
                }
            }
        }
    }
    public void firstTurn()
    {
        try
        {
            Thread.sleep(2000);

        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        if(random.nextInt(2)==0)
        {
            player1=true;
            textfield.setText("X turn");
        }
        else
        {
            player1 = false ;
            textfield.setText("O turn");
        }

    }

    public void check()
    {
        if((b[0].getText()=="X") &&(b[1].getText()=="X") && (b[2].getText()=="X"))
        {
            xWins(0,1,2);
        }

        if((b[3].getText()=="X") &&(b[4].getText()=="X") && (b[5].getText()=="X"))
        {
            xWins(3,4,5);
        }
        if((b[6].getText()=="X") &&(b[7].getText()=="X") && (b[8].getText()=="X"))
        {
            xWins(6,7,8);
        }
        if((b[0].getText()=="X") &&(b[3].getText()=="X") && (b[6].getText()=="X"))
        {
            xWins(0,3,6);
        }
        if((b[1].getText()=="X") &&(b[4].getText()=="X") && (b[7].getText()=="X"))
        {
            xWins(1,4,7);
        }
        if((b[2].getText()=="X") &&(b[5].getText()=="X") && (b[8].getText()=="X"))
        {
            xWins(2,5,8);
        }
        if((b[0].getText()=="X") &&(b[4].getText()=="X") && (b[8].getText()=="X"))
        {
            xWins(0,4,8);
        }
        if((b[2].getText()=="X") &&(b[4].getText()=="X") && (b[6].getText()=="X"))
        {
            xWins(2,4,6);
        }

        // owins

        if((b[0].getText()=="O") &&(b[1].getText()=="O") && (b[2].getText()=="O"))
        {
            oWins(0,1,2);
        }

        if((b[3].getText()=="O") &&(b[4].getText()=="O") && (b[5].getText()=="O"))
        {
            oWins(3,4,5);
        }
        if((b[6].getText()=="O") &&(b[7].getText()=="O") && (b[8].getText()=="O"))
        {
            oWins(6,7,8);
        }
        if((b[0].getText()=="O") &&(b[3].getText()=="O") && (b[6].getText()=="O"))
        {
            oWins(0,3,6);
        }
        if((b[1].getText()=="O") &&(b[4].getText()=="O") && (b[7].getText()=="O"))
        {
            oWins(1,4,7);
        }
        if((b[2].getText()=="O") &&(b[5].getText()=="O") && (b[8].getText()=="O"))
        {
            oWins(2,5,8);
        }
        if((b[0].getText()=="O") &&(b[4].getText()=="O") && (b[8].getText()=="O"))
        {
            oWins(0,4,8);
        }
        if((b[2].getText()=="O") &&(b[4].getText()=="O") && (b[6].getText()=="O"))
        {
            oWins(2,4,6);
        }
    }

    public void xWins(int x , int y  , int z)
    {
        b[x].setBackground(Color.GREEN);
        b[y].setBackground(Color.GREEN);
        b[z].setBackground(Color.GREEN);

        for(int i = 0 ; i< 9 ; i++)
        {
            b[i].setEnabled(false);

        }
        textfield.setText("X wins!");
    }

    public void oWins(int a , int s  , int d)
    {
        b[a].setBackground(Color.GREEN);
        b[s].setBackground(Color.GREEN);
        b[d].setBackground(Color.GREEN);

        for(int i = 0 ; i< 9 ; i++)
        {
            b[i].setEnabled(false);

        }
        textfield.setText("O wins!");

    }


}
