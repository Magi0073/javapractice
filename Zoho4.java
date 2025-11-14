import java.util.*;
public class Zoho4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        int L = sc.nextInt();
        int M = sc.nextInt();
        int result = maxSumTwoNoOverlap(nums, L, M);
        System.out.println(result);
    }
    public static int maxSumTwoNoOverlap(int[] nums, int L, int M) {
        int n = nums.length;
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        int maxSum = 0;
        int maxL = 0;
        for (int i = L + M; i <= n; i++) {
            int sumL = prefix[i - M] - prefix[i - M - L];
            maxL = Math.max(maxL, sumL);
            int sumM = prefix[i] - prefix[i - M];
            maxSum = Math.max(maxSum, maxL + sumM);
        }
        int maxM = 0;
        for (int i = L + M; i <= n; i++) {
            int sumM = prefix[i - L] - prefix[i - L - M];
            maxM = Math.max(maxM, sumM);
            int sumL = prefix[i] - prefix[i - L];
            maxSum = Math.max(maxSum, maxM + sumL);
        }
        return maxSum;
    }
}
