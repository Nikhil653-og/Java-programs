import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import  javax.swing.*;
public class test28 {
    public static void main(String[] args) {
        JFrame f = new JFrame();
        f.setLayout(new FlowLayout());

        JTextField tf = new JTextField("Enter name:");
        JPasswordField ps = new JPasswordField(15);

        JLabel lb = new JLabel("Are u above 18:");
        JRadioButton rd1 = new JRadioButton("yes");
        JRadioButton rd2 = new JRadioButton("No");
        ButtonGroup bg = new ButtonGroup();
        bg.add(rd1);
        bg.add(rd2);


        JButton bt = new JButton("Log in");
        JLabel lg = new JLabel("Logged out");
        
        bt.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e)
            {
                lg.setText("Logged in!");
            }
        });

        f.add(tf);
        f.add(ps);
        f.add(lb);
        f.add(rd1);
        f.add(rd2);
        f.add(bt);
        f.add(lg);
        f.setSize(300,250);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
