import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("**Welcome to Currency Converter!**");
        System.out.println("1. USD to INR");
        System.out.println("2. INR to USD");
        System.out.println("3. EURO to INR");
        System.out.println("4. INR to EURO");
        System.out.print("Enter a choice(1-4): ");
        int choice = scanner.nextInt();
        
        double amount,convertedAmount;

        switch(choice){
            case 1: 
                System.out.print("Enter amount in USD: ");
                amount = scanner.nextDouble();
                convertedAmount = usdToInr(amount);
                System.out.printf("%.2f USD = %.2f INR\n",amount,convertedAmount);
                break;

            case 2: 
                System.out.print("Enter amount in INR: ");
                amount = scanner.nextDouble();
                convertedAmount = inrToUsd(amount);
                System.out.printf("%.2f INR = %.2f USD\n",amount,convertedAmount);
                break;

            case 3: 
                System.out.print("Enter amount in EURO: ");
                amount = scanner.nextDouble();
                convertedAmount = euroToInr(amount);
                System.out.printf("%.2f EURO = %.2f INR\n",amount,convertedAmount);
                break;

            case 4: 
                System.out.print("Enter amount in INR: ");
                amount = scanner.nextDouble();
                convertedAmount = inrToEuro(amount);
                System.out.printf("%.2f INR = %.2f EURO\n",amount,convertedAmount);
                break;
            
            default:
                 System.out.println("Invalid choice.Please select option 1 to 4.");
        }
        scanner.close();
    }

    public static double usdToInr(double usd) {
            return usd * 83.47;
        }
        public static double inrToUsd(double inr) {
            return inr * 0.0119804;
        }
        public static double euroToInr(double euro) {
            return euro * 89.10;
        }
        public static double inrToEuro(double inr) {
            return inr * 0.0113;
        }
}