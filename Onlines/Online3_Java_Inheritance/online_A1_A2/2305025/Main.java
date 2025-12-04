

abstract class AbstractPayment{
    String accountIdentifier;
    double lastTransactionAmount;

    public AbstractPayment(String accountIdentifier) {
        this.accountIdentifier = accountIdentifier;
    }

    public double getLastTransactionAmount() {
        return lastTransactionAmount;
    }

    void recordTransaction(double amount){
    }
    abstract boolean validateDetails();
}
interface PaymentGateway{
    boolean processPayment(double amount);
    //abstract
    default boolean refund(double amount){
        return true;
    }
    //public void  validateDetails();
}

class CreditCardPayment extends AbstractPayment implements PaymentGateway{
    public CreditCardPayment(String accountIdentifier) {
        super(accountIdentifier);
    }

    public boolean validateDetails(){
        if(accountIdentifier.length()!=16){
            return false;
        }
        return true;
    }
    @Override
    void recordTransaction(double amount){
        if(validateDetails())
        {System.out.println("Charged " + amount + " to credit-card " + accountIdentifier);}
        else {
            System.out.println("Invalid credit card details: " + accountIdentifier);
        }
    }

    public boolean processPayment(double amount){
        this.lastTransactionAmount = amount;
        if(validateDetails())
            return true;
        return false;

    }
    public boolean refund(double amount){
        if(validateDetails())
            return true;
        return false;
    }
}

class PayPalPayment extends AbstractPayment implements PaymentGateway{
    public PayPalPayment(String accountIdentifier) {
        super(accountIdentifier);
    }

    public boolean  validateDetails(){
        if(accountIdentifier.contains("@")){
            return false;
        }
        return true;
    }

    @Override
    void recordTransaction(double amount){
        if(validateDetails())
        {
            System.out.println("Processed " + amount +  " via PayPal account " + accountIdentifier);
        }
        else {
            System.out.println("Invalid PayPal account email: " + accountIdentifier);
            System.out.println();
        }
    }

    public boolean processPayment(double amount){
        if(validateDetails())
            return true;
        return false;
    }

    public boolean refund(double amount){
        if(validateDetails())
            return true;
        return false;
    }
}

class BkashPayment extends AbstractPayment implements PaymentGateway{
    public BkashPayment(String accountIdentifier) {
        super(accountIdentifier);
    }
    public boolean validateDetails(){
        if (accountIdentifier.length()!=11 && !accountIdentifier.startsWith("01")){
            return false;
        }
        return true;
    }

    public boolean processPayment(double amount){
        if(validateDetails())
            return true;
        return false;
    }

    public boolean refund(double amount){
        if(validateDetails())
            return true;
        return false;
    }
}
public class Main {
    public static void main(String[] args) {
        PaymentGateway[] gateways = {
                new CreditCardPayment("1234-5678-9876-5432"),  // valid
                new CreditCardPayment("1234-5678-9876-543"),   // invalid length
                new CreditCardPayment("abcd-efgh-ijkl-mnop"),  // invalid digits
                new PayPalPayment("user@example.com"),         // valid
                new PayPalPayment("userexample.com"),          // missing '@'
                new PayPalPayment("@example.com"),            // invalid local part
                new BkashPayment("01712345678"),               // valid
                new BkashPayment("0198765432"),                // invalid length (10 digits)
                new BkashPayment("02712345678")                // invalid prefix
        };

        double chargeAmount = 200.00;
        for (PaymentGateway gw : gateways) {
            String name = gw.getClass().getSimpleName();
            System.out.printf("---- %s ----%n", name);
            boolean success = gw.processPayment(chargeAmount);
            System.out.printf("Payment successful? %b%n", success);
            if (success) {
                gw.refund(50.00);
                double last = ((AbstractPayment) gw).getLastTransactionAmount();
                System.out.printf("Last transaction amount: $%.2f%n", last);
            }
            System.out.println();
        }
    }
}


// Expected Output
///---- CreditCardPayment ----
// Charged $200.00 to credit card 1234-5678-9876-5432
// Payment successful? true
// Refund of $50.00 processed via CreditCardPayment
// Last transaction amount: $200.00

// ---- CreditCardPayment ----
// Invalid credit card details: 1234-5678-9876-543
// Payment successful? false

// ---- CreditCardPayment ----
// Invalid credit card details: abcd-efgh-ijkl-mnop
// Payment successful? false

// ---- PayPalPayment ----
// Processed $200.00 via PayPal account user@example.com
// Payment successful? true
// Refund of $50.00 processed via PayPalPayment
// Last transaction amount: $200.00

// ---- PayPalPayment ----
// Invalid PayPal account email: userexample.com
// Payment successful? false

// ---- PayPalPayment ----
// Invalid PayPal account email: @example.com
// Payment successful? false

// ---- BkashPayment ----
// Charged ৳200.00 from Bkash number 01712345678
// Payment successful? true
// Refund of ৳50.00 processed via BkashPayment
// Last transaction amount: ৳200.00

// ---- BkashPayment ----
// Invalid Bkash number: 0198765432
// Payment successful? false

// ---- BkashPayment ----
// Invalid Bkash number: 02712345678
// Payment successful? false