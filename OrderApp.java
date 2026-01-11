package Workshop10;


/**
 * Write a description of class OrderApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class OrderApp
{
    public static void main(String[] args) {
    NormalOrder n1=new NormalOrder(101, "Subekshya", 2000);
    PremiumOrder p1=new PremiumOrder(102, "Sita", 3000);
    System.out.println(n1);
    System.out.println("Final Amount for normal order: " + n1.calculateFinalAmount());
    System.out.println(p1);
    System.out.println("Final Amount for premium order: " + p1.calculateFinalAmount());
}
}