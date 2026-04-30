import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class game
{
    JFrame frame ;
    Container c ;
    BorderLayout b ;
    JLabel splash;

    public void splashShow () {
        frame = new JFrame();
        c = frame.getContentPane();
        b = new BorderLayout();
        c.setLayout(b);

        splash = new JLabel(new ImageIcon("C:/Users/naveed/Downloads/Cute Orange Yellow Puzzle Pieces Toys Center Store Logo.png"));
        c.add(splash, BorderLayout.CENTER);

        frame.setSize(820, 440);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        frame.setLocationRelativeTo(null); // Center the frame on the screen
        frame.setUndecorated(true); // Removes title bar and border

        //simulating a delay


        Timer t = new Timer(3000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
            }
        });

        t.setRepeats(false); // Set to fire only once
        t.start();
        frame.setVisible(true);

    }

    game()
    {
        splashShow();
    }

}
