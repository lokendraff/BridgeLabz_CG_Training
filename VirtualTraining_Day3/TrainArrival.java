package VirtualTraining_Day3;

import java.util.Scanner;

public class TrainArrival {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter departure hour: ");
        int h = sc.nextInt();

        System.out.print("Enter departure minute: ");
        int m = sc.nextInt();

        System.out.print("Enter travel duration (minutes): ");
        int dur = sc.nextInt();

        int tot = (h * 60) + m + dur;

        int days = tot / 1440;
        int rem = tot % 1440;

        int ah = rem / 60;
        int am = rem % 60;

        String hStr = "" + ah;
        if (ah < 10) {
            hStr = "0" + ah;
        }

        String mStr = "" + am;
        if (am < 10) {
            mStr = "0" + am;
        }

        if (days > 0) {
            if (days == 1) {
                System.out.println("Arrival Time: " + hStr + ":" + mStr + " (+1 day)");
            } else {
                System.out.println("Arrival Time: " + hStr + ":" + mStr + " (+" + days + " days)");
            }
        } else {
            System.out.println("Arrival Time: " + hStr + ":" + mStr);
        }
    }
}