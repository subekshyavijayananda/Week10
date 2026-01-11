package Workshop10;


/**
 * Write a description of class Order here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Order
{
    private int orderId;
    private String customerName;
    private double amount;
    public Order(int orderId, String customerName, double amount) 
    {
        this.orderId = orderId;
        this.customerName = customerName;
        this.amount = amount;
    }
    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int newOrderId) 
    {
        this.orderId = newOrderId;
    }

    public String getCustomerName() 
    {
        return customerName;
    }

    public void setCustomerName(String newCustomerName) 
    {
        this.customerName = newCustomerName;
    }

    public double getAmount() 
    {
        return amount;
    }
    public void setAmount(double newAmount)
    {
        this.amount=newAmount;
    }
    public double calculateFinalAmount() 
    {
        return amount;
    }
    public double calculateFinalAmount(double discountAmount) 
    {
        return amount - discountAmount;
    }
    @Override
    public String toString()
    {
        return "details ---> Order ID: " +this.getOrderId() +", Customer Name: " +this.getCustomerName() +", Amount: "+this.getAmount();
    }
}