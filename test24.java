import java.awt.*;
import  javax.swing.*;
public class test24 {
    public static void main(String[] args) {
        JFrame f = new JFrame();
        f.setLayout(new FlowLayout());

        JTextField tf = new JTextField("Enter name:");
        JPasswordField ps = new JPasswordField("Enter password");
        JRadioButton rd = new JRadioButton("Is it true");
        JButton bt = new JButton("Log in");
        JLabel lg = new JLabel("Logged out");
        bt.addActionListener(e->{
            lg.setText("Logged in");
            System.out.println("action happened"+e.getActionCommand());

        });
        f.add(tf);
        f.add(ps);
        f.add(rd);
        f.add(bt);
        f.add(lg);
        f.setSize(300,250);
        f.setVisible(true);
    }
}
