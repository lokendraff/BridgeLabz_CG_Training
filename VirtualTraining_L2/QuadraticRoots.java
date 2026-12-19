import java.util.Scanner;

public class QuadraticRoots {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = sc.nextDouble();

        System.out.print("Enter b: ");
        double b = sc.nextDouble();

        System.out.print("Enter c: ");
        double c = sc.nextDouble();

        if (a == 0) {
            System.out.println("Not a quadratic equation.");
            return;
        }

        double d = (b * b) - (4 * a * c);

        if (d > 0) {
            double r1 = (-b + Math.sqrt(d)) / (2 * a);
            double r2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.printf("Discriminant: %.2f | Nature: Two Real Roots\n", d);
            System.out.printf("Root 1: %.2f | Root 2: %.2f\n", r1, r2);
        } else if (d == 0) {
            double r = -b / (2 * a);
            System.out.printf("Discriminant: %.2f | Nature: One Repeated Real Root\n", d);
            System.out.printf("Root: %.2f\n", r);
        } else {
            System.out.printf("Discriminant: %.2f | Nature: Complex (No Real Roots)\n", d);
        }

        sc.close();
    }
}