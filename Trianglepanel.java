import javax.swing.*;
import java.awt.*;
public class Trianglepanel extends JPanel {
    private Triangle t;
     
    public Trianglepanel(){   
       t =new Triangle(100,50,150,150,50,150);
           System.out.println(t.toString());
    }
    
    public void updatetriangle(int x1,int y1,int x2,int y2,int x3,int y3){
        t.setl1(x1, y1);
        t.setl2(x2, y2);
        t.setl3(x3, y3);
        repaint();
    }
    
    @Override
         protected void paintComponent(Graphics g) {
             super.paintComponent(g);
             t.draw(g);
         }

}
