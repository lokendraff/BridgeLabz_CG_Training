import java.util.Scanner;

public class NextDate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Current Date: ");
        String input = sc.next();
        String[] parts = input.split("-");

        int d = Integer.parseInt(parts[0]);
        int m = Integer.parseInt(parts[1]);
        int y = Integer.parseInt(parts[2]);

        int maxDays = 31;

        if (m == 4 || m == 6 || m == 9 || m == 11) {
            maxDays = 30;
        } else if (m == 2) {
            if ((y % 4 == 0 && y % 100 != 0) || (y % 400 == 0)) {
                maxDays = 29;
            } else {
                maxDays = 28;
            }
        }

        d++;
        if (d > maxDays) {
            d = 1;
            m++;
            if (m > 12) {
                m = 1;
                y++;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%d\n", d, m, y);

        sc.close();
    }
}