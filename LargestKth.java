public class LargestKth {
    public static void main(String[] args) {
        int[] nums = {3, 2, 1, 5, 6, 4};
        int k = 2;

        boolean[] used = new boolean[nums.length]; // track visited elements
        int result = Integer.MIN_VALUE;

        for (int count = 0; count < k; count++) {
            int maxVal = Integer.MIN_VALUE;
            int maxIndex = -1;

            // Find the largest unused element
            for (int i = 0; i < nums.length; i++) {
                if (!used[i] && nums[i] > maxVal) {
                    maxVal = nums[i];
                    maxIndex = i;
                }
            }

            // Mark as used
            used[maxIndex] = true;
            result = maxVal;
        }

        System.out.println("The " + k + "-th largest element is: " + result);
    }
}

