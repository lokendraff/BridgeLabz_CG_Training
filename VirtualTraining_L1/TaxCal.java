import java.util.Scanner;

public class TaxCal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Annual Taxable Income: Rs ");
        double inc = sc.nextDouble();
        
        double tax = 0;
        
        if (inc <= 300000) {
            tax = 0;
        } else if (inc <= 700000) {
            tax = (inc - 300000) * 0.05;
        } else if (inc <= 1200000) {
            tax = (400000 * 0.05) + (inc - 700000) * 0.10;
        } else {
            tax = (400000 * 0.05) + (500000 * 0.10) + (inc - 1200000) * 0.15;
        }
        
        double cess = tax * 0.04;
        double totTax = tax + cess;
        double net = inc - totTax;
        System.out.printf("Base Tax       : Rs %.2f\n", tax);
        System.out.printf("Cess (4%%)      : Rs %.2f\n", cess);
        System.out.printf("Total Tax      : Rs %.2f\n", totTax);
        System.out.printf("Net Take-Home  : Rs %.2f\n", net);
    }
}