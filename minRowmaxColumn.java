//// //4.min in row and max in col in matrix
import java.util.*;
class minRowmaxColumn {
    public static void main(String[] args) {
        int[][] arr = {
                {3, 11, 7},
                {5, 9, 14},
                {2, 4, 5,}
        };
        int row = arr.length;
        int col = arr[0].length;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (ismax(arr[i][j], i, j, arr) && ismin(arr[i][j], i, j, arr)) {
                    System.out.print(arr[i][j]);
                }
            }
        }
    }

    public static boolean ismax(int val, int i, int j, int[][] arr) {
        int row = arr.length;
        int col = arr[0].length;
        boolean ans = false;
        int max = val;
        for (int a = 0; a < row; a++) {
            if (arr[a][j] > max) {
                max = arr[a][j];
            }

        }
        if (max == val) {
            ans = true;
        } else {
            ans = false;
        }
        return ans;
    }

    public static boolean ismin(int val, int i, int j, int[][] arr) {
        int col = arr[0].length;
        boolean ans = false;
        int min = val;
        for (int a = 0; a < col; a++) {
            if (arr[i][a] < min) {
                min = arr[i][a];
            }
        }
        if (min == val) {
            ans = true;
        } else {
            ans = false;
        }
        return ans;
    }
}