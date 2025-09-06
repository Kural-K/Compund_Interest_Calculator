import java.util.Scanner;
public class Main{
    public static void main(String[] args){

        Scanner ac = new Scanner(System.in);

        double principal;
        double rate;
        int timesCompounded;
        int years;
        double amount;

        System.out.print("Enter the principal amount: ");
        principal = ac.nextDouble();

        System.out.print("Enter the interest rate (in %): ");
        rate = ac.nextDouble() / 100;

        System.out.print("Enter the # of times compounded per year: ");
        timesCompounded = ac.nextInt();

        System.out.print("Enter the # of years: ");
        years = ac.nextInt();

        amount = principal * Math.pow(1 + rate / timesCompounded, timesCompounded * years);

        System.out.printf("The amount after " + years + " year is: $%.2f", amount);

        ac.close();

    }
}