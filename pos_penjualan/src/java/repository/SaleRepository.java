package repository;
import java.util.*;import models.*;
public class SaleRepository {private List<SaleTransaction> transactions=new ArrayList<SaleTransaction>();
 public synchronized void saveSaleTransaction(SaleTransaction transaction){if(transaction!=null&&transaction.isPaid())transactions.add(transaction);}
 public synchronized List<SaleTransaction> getSalesSummary(Date startDate,Date endDate){List<SaleTransaction> out=new ArrayList<SaleTransaction>();for(SaleTransaction t:transactions){Date d=t.getTransactionDate();if((startDate==null||!d.before(startDate))&&(endDate==null||!d.after(endDate)))out.add(t);}return out;}
 public synchronized List<SaleTransaction> getAll(){return new ArrayList<SaleTransaction>(transactions);}
}
