import java.util.Scanner;

public class ClockAngle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Time: ");
        String time = sc.next();
        String[] parts = time.split(":");

        int h = Integer.parseInt(parts[0]);
        int m = Integer.parseInt(parts[1]);

        double hAngle = (h % 12) * 30 + m * 0.5;
        double mAngle = m * 6;

        double diff = Math.abs(hAngle - mAngle);
        if (diff > 180) {
            diff = 360 - diff;
        }

        System.out.println("Smaller Hand Angle at " + time + " -> " + diff + " degrees");
    }
}