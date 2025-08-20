import java.awt.*;
public class Triangle {
private int x1,x2,x3,y1,y2,y3;

    Line l1=new Line(x1, y1);
    Line l2=new Line(x2, y2);
    Line l3=new Line(x3, y3);
    
     public Triangle(int x1,int y1,int x2,int y2,int x3,int y3){
        this.x1=x1;
        this.x2=x2;
        this.x3=x3;
        this.y1=y1;
        this.y2=y2;
        this.y3=y3;
    }
    public void setl1(int xxx,int yyy){
         x1=xxx;
         y1=yyy;
    }
    public void setl2(int xxx,int yyy){
         x2=xxx;
         y2=yyy;
    }
    public void setl3(int xxx,int yyy){
         x3=xxx;
         y3=yyy;
    }
    public int getl1X(){
        return x1;
    }
     public int getl1Y(){
        return y1;
    }
     public int getl2X(){
        return x2;
    }
     public int getl2Y(){
        return y2;
    }
     public int getl3X(){
        return x3;
    }
     public int getl3Y(){
        return y3;
    }
   public void draw(Graphics g){
      int[] xpoint={getl1X(),getl2X(),getl3X()};
      int[] ypoint={getl1Y(),getl2Y(),getl3Y()};
    g.drawPolygon(xpoint,ypoint,3);
   }
    @Override
    public String toString() {
        
        return "Line 1 :" +"\n"+"x = "+getl1X()+" , y = "+getl1Y()+"\n Line 2 :" +"\n"+"x = "+getl2X()+" , y = "+getl2Y()+"\n Line 3" +"\n"+"x = "+getl3X()+" , y = "+getl3Y();
    }

}