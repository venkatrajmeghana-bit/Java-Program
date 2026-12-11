import java.util.Scanner;

// ABSTRACT PARENT CLASS
abstract class CurrencyConverterBase {
    protected double amt;

    // CONSTRUCTOR
    public CurrencyConverterBase(double amt) {
        this.amt = amt;
    }

    // ABSTRACT METHOD
    public abstract void convert();

    // METHOD OVERLOADING - Method 1
    public void displayConversion(String from, String to, double rate) {
        System.out.println("1 " + from + " = " + rate + " " + to);
        System.out.println();
        System.out.println(amt + " " + from + " = " + (amt * rate) + " " + to);
        System.out.println();
    }

    // METHOD OVERLOADING - Method 2
    public void displayConversion(String from, String to, double rate, int decimals) {
        System.out.println("1 " + from + " = " + rate + " " + to);
        System.out.println();
        System.out.printf("%." + decimals + "f %s = %." + decimals + "f %s%n",
                amt, from, amt * rate, to);
        System.out.println();
    }
}

// INHERITANCE
class RupeeConverter extends CurrencyConverterBase {

    public RupeeConverter(double amt) {
        super(amt);
    }

    // METHOD OVERRIDING
    public void convert() {
        displayConversion("Rupee", "Dollar", 0.011);
        displayConversion("Rupee", "Euro", 0.0094, 2);
    }
}

class DollarConverter extends CurrencyConverterBase {

    public DollarConverter(double amt) {
        super(amt);
    }

    // METHOD OVERRIDING
    public void convert() {
        displayConversion("Dollar", "Rupee", 95.08);
        displayConversion("Dollar", "Euro", 0.89, 2);
    }
}

class EuroConverter extends CurrencyConverterBase {

    public EuroConverter(double amt) {
        super(amt);
    }

    // METHOD OVERRIDING
    public void convert() {
        displayConversion("Euro", "Rupee", 106.75);
        displayConversion("Euro", "Dollar", 1.12, 2);
    }
}

public class CurrencyConverter {

    public static void main(String[] args) {

        System.out.println("1 Rupee");
        System.out.println("2 Dollar");
        System.out.println("3 Euro");

        Scanner sc = new Scanner(System.in);

        System.out.println("Choose the currency");
        int choice = sc.nextInt();

        System.out.println("Enter the amount");
        double amount = sc.nextDouble();

        System.out.println(" ");

        // POLYMORPHISM
        CurrencyConverterBase converter;

        switch (choice) {
            case 1:
                converter = new RupeeConverter(amount);
                break;

            case 2:
                converter = new DollarConverter(amount);
                break;

            case 3:
                converter = new EuroConverter(amount);
                break;

            default:
                System.out.println("Invalid choice");
                sc.close();
                return;
        }

        converter.convert();

        sc.close();
    }
}