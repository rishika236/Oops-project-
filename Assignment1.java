import java.util.Scanner;

public class CompoundInterestCalculator {

    public static double calculateCompoundInterest(double principal, double rate, double time, int n) {
        double amount = principal * Math.pow((1 + (rate / (100 * n))), n * time);
        return amount - principal; 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter Principal amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter Rate of Interest (%): ");
        double rate = sc.nextDouble();

        System.out.print("Enter Time (in years): ");
        double time = sc.nextDouble();

        System.out.print("Enter number of times interest is compounded per year: ");
        int n = sc.nextInt();

        
        double ci = calculateCompoundInterest(principal, rate, time, n);

        
        System.out.println("Compound Interest = " + ci);

        sc.close();
    }
}
