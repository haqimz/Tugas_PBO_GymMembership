package models;
public class Merchandise extends Product { private String size,material,color;
 public Merchandise(String id,String name,double price,int stock,String size,String material,String color){super(id,name,price,stock);this.size=size;this.material=material;this.color=color;}
 public boolean checkSizeAvailability(String requestedSize){return size!=null&&size.equalsIgnoreCase(requestedSize);}
 public double calculateDiscount(){return 0.05;} public String getCategory(){return "Merchandise";}
 public String getExtraDetails(){return "Size: "+size+", Material: "+material+", Color: "+color;}
}
