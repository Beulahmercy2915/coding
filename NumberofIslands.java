import java.util.*;

public class NumberofIslands {

    static int rows, cols;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        rows = 3;
        cols = 4;

        int[][] grid = new int[rows][cols];

        System.out.println("Enter grid values (0 or 1):");
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                grid[i][j] = sc.nextInt();
            }
        }
        int count = 0;

        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {

                if(grid[i][j] == 1) {
                    count++;
                    dfs(grid, i, j);
                }
            }
        }

        System.out.println("Number of Islands: " + count);
        sc.close();
    }

  
    public static void dfs(int[][] grid, int i, int j) {

      
        if(i < 0 || j < 0 || i >= rows || j >= cols || grid[i][j] == 0) {
            return;
        }

        grid[i][j] = 0;
        dfs(grid, i+1, j);
        dfs(grid, i-1, j);
        dfs(grid, i, j+1);
        dfs(grid, i, j-1);
    }
}