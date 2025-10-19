    // represents a beverage that can be sold at my store//


public class Beverages{
  private String size;
  private double price;

  // No argument constructor declaring defaut values for the size and price of the beverages 
  public Beverages(){
    size = "Small";
    price = 4.99;
    
  }
  // Parameterized constructor for both price and size//
  public Beverages(String size, double price){
    this.size = size;
    this.price = price;
    
  }
  // Access modifiers for price and size//
  public String getSize(){
    return size;
  }
  //Mutator modifeier for price and size//
  public void setSize(String newSize){
    size = newSize;
  }
  public void setPrice(double newPrice){
    if (price<0){
      price = 0.0;
    } else if (price>=0){
      price = newPrice;
    }
    }
  //toString method used to return a string 
  public String toString(){
    return("Size:" + this.size + "\nPrice" + this.price);
  }
  }