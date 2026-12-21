package schoolmanagement;

import java.io.Serializable;

public class FeeRecord implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String studentId, description, dueDate;
    private final double totalAmount;
    private double amountPaid;
    public FeeRecord(String studentId,String description,String dueDate,double totalAmount,double amountPaid){
        this.studentId=studentId;this.description=description;this.dueDate=dueDate;this.totalAmount=totalAmount;this.amountPaid=amountPaid;
    }
    public String getStudentId(){return studentId;}
    public String getDescription(){return description;}
    public String getDueDate(){return dueDate;}
    public double getTotalAmount(){return totalAmount;}
    public double getAmountPaid(){return amountPaid;}
    public double getBalance(){return totalAmount-amountPaid;}
    public String getStatus(){return getBalance()==0?"PAID":amountPaid==0?"UNPAID":"PARTIALLY PAID";}
    public boolean addPayment(double amount){if(amount<=0||amount>getBalance())return false;amountPaid+=amount;return true;}
    @Override public String toString(){
        return "Student: "+studentId+" | "+description+" | Due: "+dueDate+" | Total: "+totalAmount+
            " | Paid: "+amountPaid+" | Balance: "+getBalance()+" | "+getStatus();
    }
}
