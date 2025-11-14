import java.util.*;

public class puzzle {
    static int[] dx = {-1,-1,-1,0,0,1,1,1};
    static int[] dy = {-1,0,1,-1,1,-1,0,1};

    static boolean search(char[][] grid, int x, int y, String word) {

        if (grid[x][y] != word.charAt(0)) return false;

        int n = grid.length;
        for (int i = 0; i < 8; i++) {
            int nx = x + dx[i], ny = y + dy[i], k;
            for (k = 1; k < word.length(); k++) {

                if (nx < 0 || ny < 0 || nx >= n || ny >= n) break;
                if (grid[nx][ny] != word.charAt(k)) break;

                nx += dx[i];
                ny += dy[i];
            }
            if (k == word.length()) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char[][] grid = new char[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++){
                grid[i][j] = sc.next().charAt(0);
            }
        }
        String word = sc.next();
        int count = 0;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                if (search(grid, i, j, word)) count++;
        System.out.println(count);
    }
}