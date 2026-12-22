package VirtualTraining_Day4;

import java.util.Scanner;

public class SaddlePoint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] grid = new int[3][3];
        System.out.println("Enter 3x3 grid elements:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = sc.nextInt();
            }
        }
        boolean found = false;
        for (int i = 0; i < 3; i++) {
            int minVal = grid[i][0];
            int minCol = 0;
            for (int j = 1; j < 3; j++) {
                if (grid[i][j] < minVal) {
                    minVal = grid[i][j];
                    minCol = j;
                }
            }

            boolean isMaxInCol = true;
            for (int k = 0; k < 3; k++) {
                if (grid[k][minCol] > minVal) {
                    isMaxInCol = false;
                    break;
                }
            }

            if (isMaxInCol) {
                System.out.println("Saddle Point: " + minVal + " at (Row " + (i + 1) + ", Col " + (minCol + 1) + ")");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point found");
        }
    }
}