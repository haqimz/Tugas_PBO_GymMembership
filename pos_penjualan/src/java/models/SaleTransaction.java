package models;
import java.util.*; import integration.Staff;
public class SaleTransaction {
 private String transactionId; private Date transactionDate; private double totalAmount; private Staff staff; private List<Product> items=new ArrayList<Product>(); private List<Integer> quantities=new ArrayList<Integer>(); private boolean paid;
 public SaleTransaction(String id,Staff staff){transactionId=id;transactionDate=new Date();this.staff=staff;}
 public void addItem(Product product,int quantity){if(product==null||!product.checkStockAvailability(quantity))throw new IllegalArgumentException("Produk tidak ada atau stok tidak cukup: "+(product==null?"":product.getName()));items.add(product);quantities.add(quantity);}
 public double calculateTotal(){totalAmount=0;for(int i=0;i<items.size();i++)totalAmount+=items.get(i).getDiscountedPrice()*quantities.get(i);return totalAmount;}
 public boolean processPayment(){if(paid)return false;for(int i=0;i<items.size();i++)if(!items.get(i).checkStockAvailability(quantities.get(i)))throw new IllegalArgumentException("Stok berubah/tidak cukup untuk "+items.get(i).getName());for(int i=0;i<items.size();i++)items.get(i).updateStock(-quantities.get(i));calculateTotal();paid=true;return true;}
 public String getTransactionId(){return transactionId;} public Date getTransactionDate(){return transactionDate;} public double getTotalAmount(){return totalAmount;} public Staff getStaff(){return staff;} public List<Product> getItems(){return items;} public List<Integer> getQuantities(){return quantities;} public boolean isPaid(){return paid;}
}
