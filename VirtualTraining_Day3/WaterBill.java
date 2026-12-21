package VirtualTraining_Day3;

import java.util.Scanner;

public class WaterBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Usage (kL): ");
        double kl = sc.nextDouble();

        double charge = 0;

        if (kl <= 20) {
            charge = kl * 15;
        } else if (kl <= 50) {
            charge = (20 * 15) + (kl - 20) * 28;
        } else {
            charge = (20 * 15) + (30 * 28) + (kl - 50) * 42;
        }

        double total = charge;

        if (kl < 15) {
            double rebate = 100.0;
            total = charge - rebate;
            if (total < 0) total = 0;
            System.out.printf("Usage Charge: Rs %.2f | Rebate: Rs %.2f | Total: Rs %.2f\n", charge, rebate, total);
        } else if (kl > 60) {
            double levy = charge * 0.12;
            total = charge + levy;
            System.out.printf("Usage Charge: Rs %.2f | Levy (12%%): Rs %.2f | Total: Rs %.2f\n", charge, levy, total);
        } else {
            System.out.printf("Usage Charge: Rs %.2f | Total: Rs %.2f\n", charge, total);
        }

        sc.close();
    }
}