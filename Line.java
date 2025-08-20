public class Line {
private  int xx;
private  int yy;
  Point a=new Point( xx, yy);
  Point b=new Point( xx, yy);
  
  public Line(int xx,int yy){
    this.xx=xx;
    this.yy=yy;
  }
  public void setA(int xx,int yy){
   this.xx=xx;
    this.yy=yy;
  }
  public void setB(int xx,int yy){
    this.xx=xx;
    this.yy=yy;
  }
  public int getAX(){
    return xx;
  }
  public int getAY(){
    return yy;
  }
  public int getBX(){
    return xx;
  }
  public int getBY(){
    return yy;
  }

}