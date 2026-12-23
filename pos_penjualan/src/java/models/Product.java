package models;
public abstract class Product implements Sellable {
 protected String productId,name; protected double price; protected int stock;
 public Product(String productId,String name,double price,int stock){this.productId=productId;this.name=name;this.price=price;this.stock=stock;}
 public String getProductId(){return productId;} public String getName(){return name;} public double getPrice(){return price;} public int getStock(){return stock;}
 public void updateStock(int quantity){if(stock+quantity<0)throw new IllegalArgumentException("Stok tidak mencukupi.");stock+=quantity;}
 public String getProductDetails(){return productId+" - "+name+" | Rp"+price+" | stok "+stock;}
 public boolean checkStockAvailability(int quantity){return quantity>0&&stock>=quantity;}
 public abstract double calculateDiscount(); public abstract String getCategory(); public abstract String getExtraDetails();
 public double getDiscountedPrice(){return price-price*calculateDiscount();}
}
