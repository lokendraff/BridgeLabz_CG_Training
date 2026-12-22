package VirtualTraining_Day4;

import java.util.Arrays;
import java.util.Scanner;

public class GridRotate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] grid = new int[3][3];
        System.out.println("Enter 3x3 grid elements:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = i + 1; j < 3; j++) {
                int temp = grid[i][j];
                grid[i][j] = grid[j][i];
                grid[j][i] = temp;
            }
        }

        for (int i = 0; i < 3; i++) {
            int left = 0;
            int right = 2;
            while (left < right) {
                int temp = grid[i][left];
                grid[i][left] = grid[i][right];
                grid[i][right] = temp;
                left++;
                right--;
            }
        }

        System.out.println("Rotated 90 Clockwise:");
        for (int i = 0; i < 3; i++) {
            System.out.println(Arrays.toString(grid[i]));
        }
    }
}
