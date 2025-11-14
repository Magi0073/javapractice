import java.util.Scanner;

public class pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int n = s.length();
        int lines = (n % 2 == 0) ? n + 1 : n;
        int mid = (lines + 1) / 2;

        for (int i = 1; i <= lines; i++) {
            if (i == mid) {
                if (n % 2 == 0) {
                    for (int j = 0; j < n; j++) {
                        System.out.print(s.charAt(j));
                        if (j == mid - 2) System.out.print(" *");
                        if (j < n - 1) System.out.print(" ");
                    }
                } else {
                    for (int j = 0; j < n; j++) {
                        System.out.print(s.charAt(j));
                        if (j < n - 1) System.out.print(" ");
                    }
                }
            } else {
                int pos = (i < mid) ? i - 1 : lines - i;
                int left = pos;
                int right = n - pos - 1;

                for (int j = 0; j < n; j++) {
                    if (j == left || j == right)
                        System.out.print(s.charAt(j));
                    else
                        System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
