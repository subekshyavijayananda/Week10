package Workshop10;


/**
 * Write a description of class NormalOrder here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class NormalOrder extends Order
{
    public NormalOrder(int orderId, String customerName, double amount) 
    {
        super(orderId, customerName, amount);
    }
    @Override
    public double calculateFinalAmount()
    {
        double amountNormal=super.calculateFinalAmount();
        return amountNormal+100;
    }
    public double calculateFinalAmount(double discountAmount)
    {
       double NormalfinalAmount = calculateFinalAmount();
       return NormalfinalAmount - discountAmount;
    }
    @Override
    public String toString()
    {
        return super.toString();
    }
}