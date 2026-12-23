package models;
public class Supplement extends Product { private String flavor,servingSize,weight;
 public Supplement(String id,String name,double price,int stock,String flavor,String servingSize,String weight){super(id,name,price,stock);this.flavor=flavor;this.servingSize=servingSize;this.weight=weight;}
 public boolean checkBPOM(){return true;} public double calculateDiscount(){return 0.10;} public String getCategory(){return "Supplement";}
 public String getExtraDetails(){return "Flavor: "+flavor+", Serving: "+servingSize+", Weight: "+weight;}
}
