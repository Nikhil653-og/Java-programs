import  java.awt.*;

public class test23 {
    public static void main(String[] args) {
        Frame f = new Frame("Hello frame 1");
        f.setLayout(new FlowLayout());
   
        Button b = new Button("Click here");
        Checkbox c = new  Checkbox("Fixed");
        Label status = new Label("Waiting for click...");
        b.addActionListener(e->{
            status.setText("Clicked the button");
            System.out.println("Action occured"+e.getActionCommand());
        });
        f.add(b);
        f.add(c);
        f.add(status);
        f.setSize(200,150);
        f.setVisible(true);
    }
}
