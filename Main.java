import javax.swing.*;
public class Main {
    public static void main(String[] args) {
        
        /* frame */
        JFrame frame=new JFrame();
        frame.setSize(400,400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        

        Trianglepanel panel=new Trianglepanel();
        frame.add(panel);
        frame.setVisible(true);

        panel.updatetriangle(100,50,150,150,50,150);
      
    }
}