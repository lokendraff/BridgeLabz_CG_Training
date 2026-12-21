package VirtualTraining_Day3;

import java.util.Scanner;

public class ParcelPriority {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Fragile (Yes/No): ");
        String frag = sc.next();

        System.out.print("Perishable (Yes/No): ");
        String peri = sc.next();

        System.out.print("Express (Yes/No): ");
        String exp = sc.next();

        System.out.print("Distance (km): ");
        int dist = sc.nextInt();

        int score = 0;

        if (frag.equalsIgnoreCase("Yes")) {
            score = score + 40;
        }
        if (peri.equalsIgnoreCase("Yes")) {
            score = score + 50;
        }
        if (exp.equalsIgnoreCase("Yes")) {
            score = score + 30;
        }
        if (dist > 200) {
            score = score + 20;
        }

        String tier = "";
        if (score >= 80) {
            tier = "Tier-1 Urgent";
        } else if (score >= 40) {
            tier = "Tier-2 Fast";
        } else {
            tier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + score + " | Tier: " + tier);
    }
}