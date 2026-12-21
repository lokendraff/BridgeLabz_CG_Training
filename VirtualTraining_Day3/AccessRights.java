package VirtualTraining_Day3;
import java.util.Scanner;  

public class AccessRights {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Permission Code: ");
        int code = sc.nextInt();

        String view = ((code & 1) != 0) ? "Yes" : "No";
        String edit = ((code & 2) != 0) ? "Yes" : "No";
        String del  = ((code & 4) != 0) ? "Yes" : "No";

        System.out.println("Code " + code + " -> View: " + view + " | Edit: " + edit + " | Delete: " + del);

        sc.close();
    }
}