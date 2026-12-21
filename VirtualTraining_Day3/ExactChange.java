package VirtualTraining_Day3;

import java.util.Scanner;

public class ExactChange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Paid Amount (Rs): ");
        int paid = sc.nextInt();

        System.out.print("Ticket Fare (Rs): ");
        int fare = sc.nextInt();

        int change = paid - fare;
        System.out.println("Change Owed: Rs " + change);

        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        boolean nextNote = true;

        for (int i = 0; i < notes.length; i++) {
            int count = change / notes[i];
            if (count > 0) {
                if (!nextNote) {
                    System.out.print(" | ");
                }
                System.out.print(notes[i] + "x" + count);
                change = change % notes[i];
                nextNote = false;
            }
        }
        System.out.println();

        sc.close();
    }
}