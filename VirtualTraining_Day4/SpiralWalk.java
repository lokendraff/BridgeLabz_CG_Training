package VirtualTraining_Day4;
import java.util.*;

public class SpiralWalk {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] grid = new int[3][3];
        System.out.println("Enter 3x3 grid elements:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = sc.nextInt();
            }
        }
        int top = 0, bottom = 2;
        int left = 0, right = 2;

        ArrayList<Integer> ans = new ArrayList<>();

        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) {
                ans.add(grid[top][j]);
            }
            top++;

            for (int i = top; i <= bottom; i++) {
                ans.add(grid[i][right]);
            }
            right--;

            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    ans.add(grid[bottom][j]);
                }
                bottom--;
            }

            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    ans.add(grid[i][left]);
                }
                left++;
            }
        }

        System.out.println("Spiral Order: " + ans);
    }
}