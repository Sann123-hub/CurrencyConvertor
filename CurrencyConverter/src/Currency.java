
import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== Currency Converter =====");
        System.out.print("Enter amount in USD: ");

        double usd = sc.nextDouble();

        double inr = usd * 87.20;

        System.out.println("INR = ₹" + inr);

        sc.close();
    }
}