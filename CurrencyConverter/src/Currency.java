public class Currency{

    
    static final double USD_RATE = 86.0;
    static final double EUR_RATE = 100.0;
    static final double GBP_RATE = 116.0;
    static final double JPY_RATE = 0.60;

    public static void main(String[] args) {

        double inr = 5000.0;

        System.out.println("==============================================");
        System.out.println("         CURRENCY CONVERTER SYSTEM");
        System.out.println("==============================================");
        System.out.println("Base Currency : Indian Rupee (INR)");
        System.out.println("Amount        : ₹" + inr);
        System.out.println();

        convertToUSD(inr);
        convertToEUR(inr);
        convertToGBP(inr);
        convertToJPY(inr);

        System.out.println("----------------------------------------------");
        System.out.println("Currency conversion completed successfully.");
        System.out.println("==============================================");
    }

    public static void convertToUSD(double inr) {
        double usd = inr / USD_RATE;
        System.out.printf("USD : $%.2f%n", usd);
    }

    public static void convertToEUR(double inr) {
        double eur = inr / EUR_RATE;
        System.out.printf("EUR : €%.2f%n", eur);
    }

    public static void convertToGBP(double inr) {
        double gbp = inr / GBP_RATE;
        System.out.printf("GBP : £%.2f%n", gbp);
    }

    public static void convertToJPY(double inr) {
        double jpy = inr / JPY_RATE;
        System.out.printf("JPY : ¥%.2f%n", jpy);
    }
}
