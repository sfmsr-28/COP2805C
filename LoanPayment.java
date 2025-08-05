import java.util.Scanner;

public class LoanPayment
{
    public static void main(String[] args) {
        final int MONTHS_IN_YEAR = 12;
        double monthlyPayment, principal, term, growthFactor,
                yearlyRate, monthlyRate, numPayments,
                numerator, denominator;
        Scanner kybd = new Scanner(System.in);

        System.out.print("Enter amount borrowed: ");
        principal = kybd.nextDouble();
        //System.out.println("Principle: " + principal);

        System.out.print("Enter loan rate as a percentage, " +
                "(e.g., for 5% rate, enter 5): ");
        yearlyRate = kybd.nextDouble();
        monthlyRate = (yearlyRate / 100) / 12;
        //System.out.println("Monthy Rate: " + monthlyRate);

        System.out.print("Enter term in years: ");
        term = kybd.nextDouble();
        numPayments = term * 12;
        //System.out.println("Number of Payments: " + numPayments);

        growthFactor = Math.pow((1 + monthlyRate), numPayments);
        //System.out.println("Rate Factor: " + growthFactor);

        numerator = principal * monthlyRate * growthFactor;
        denominator = (growthFactor - 1);
        monthlyPayment = numerator / denominator;
        System.out.println("\nMonthly Payment: " + monthlyPayment);
        System.out.println("Total Payments: " + monthlyPayment * numPayments);

        // Recalculate for 0.5% increased yearly rate
        double increasedPayment;
        yearlyRate += 0.5;
        monthlyRate = (yearlyRate / 100) / 12;
        growthFactor = Math.pow((1 + monthlyRate), numPayments);
        numerator = principal * monthlyRate * growthFactor;
        denominator = (growthFactor - 1);
        increasedPayment = numerator / denominator;
        System.out.println("\nIncreased monthly Payment with 0.5% hike " +
                "in yearly interest rate: " + increasedPayment);
        System.out.println("Difference in payments over the term: " +
                (increasedPayment - monthlyPayment) * numPayments);
        System.out.println("Increased Total Payments: " +
                (((increasedPayment - monthlyPayment) * numPayments) +
                        (monthlyPayment * numPayments))) ;
    }
}
