import java.util.Scanner;

public class HotelTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Room (S/D/U): ");
        char room = sc.next().toUpperCase().charAt(0);

        System.out.print("Nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak Season (Yes/No): ");
        String peak = sc.next();

        System.out.print("Weekend (Yes/No): ");
        String weekend = sc.next();

        System.out.print("Breakfast (Yes/No): ");
        String breakfast = sc.next();

        double base = 0;
        switch (room) {
            case 'S': base = 2500; break;
            case 'D': base = 4000; break;
            case 'U': base = 7000; break;
            default:
                System.out.println("Invalid Room Type");
                return;
        }

        double nightly = base;
        if (peak.equalsIgnoreCase("Yes")) {
            nightly = nightly + (base * 0.25);
        }
        if (weekend.equalsIgnoreCase("Yes")) {
            nightly = nightly + 500;
        }
        if (breakfast.equalsIgnoreCase("Yes")) {
            nightly = nightly + 350;
        }

        double total = nightly * nights;

        System.out.printf("Nightly Rate : Rs %.2f\n", nightly);
        System.out.printf("%d-Night Total: Rs %.2f\n", nights, total);

        sc.close();
    }
}