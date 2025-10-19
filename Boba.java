public class Boba extends Beverages{
  private boolean hasBoba;
  public Boba(){
    hasBoba = false;
  }
public Boba(String size,double price,boolean hasBoba){
  super(size,price);
  this.hasBoba = hasBoba;
}
public void setHasBoba(boolean newHasBoba){
  hasBoba = newHasBoba;
}
  public String toString(){
    return super.toString() + "\nHasBoba:?" + this.hasBoba;
  }

  
}