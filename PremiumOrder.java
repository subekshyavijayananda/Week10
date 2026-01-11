package Workshop10;


/**
 * Write a description of class PremiumOrder here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PremiumOrder extends Order
{
    public PremiumOrder(int orderId, String customerName, double amount) 
    {
        super(orderId, customerName, amount);
    }
    @Override
    public double calculateFinalAmount()
    {
        double amountPremium=super.calculateFinalAmount();
        return amountPremium+200;
    }
    public double calculateFinalAmount(double discountAmount)
    {
       double PremiumfinalAmount = calculateFinalAmount();
       return PremiumfinalAmount - discountAmount;
    }
    @Override
    public String toString()
    {
        return super.toString();
    }
}