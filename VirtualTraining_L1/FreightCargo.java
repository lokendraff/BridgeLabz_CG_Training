import java.util.Scanner;

public class FreightCargo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Zone (N/S/E/W): ");
        char z = sc.next().toUpperCase().charAt(0);

        System.out.print("Weight (kg): ");
        double wt = sc.nextDouble();

        System.out.print("Hazardous (Yes/No): ");
        String haz = sc.next();

        System.out.print("Priority (Yes/No): ");
        String prio = sc.next();

        double rate = 0;
        switch (z) {
            case 'N': rate = 12; break;
            case 'S': rate = 15; break;
            case 'E': rate = 18; break;
            case 'W': rate = 14; break;
            default:
                System.out.println("Invalid Zone");
                return;
        }

        double base = wt * rate;
        double heavyFee = 0;
        if (wt > 50) {
            heavyFee = base * 0.10;
        }

        double hazFee = 0;
        if (haz.equalsIgnoreCase("Yes")) {
            hazFee = 500.0;
        }

        double total = base + heavyFee + hazFee;
        if (prio.equalsIgnoreCase("Yes")) {
            total = total * 1.25;
        }

        System.out.printf("Zone Base Charge  : Rs %.2f\n", base);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f\n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f\n", hazFee);
        System.out.printf("Priority Total    : Rs %.2f\n", total);
    }
}