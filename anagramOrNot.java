import java.util.Scanner;

public class anagramOrNot {

    public static boolean areAnagrams(String s1, String s2) {
        // Remove spaces and make lowercase
        s1 = s1.replaceAll("\\s+", "").toLowerCase();
        s2 = s2.replaceAll("\\s+", "").toLowerCase();

        // If lengths differ, not anagrams
        if (s1.length() != s2.length()) {
            return false;
        }

        // Frequency array for ASCII characters
        int[] freq = new int[256];

        // Count chars in s1
        for (char c : s1.toCharArray()) {
            freq[c]++;
        }

        // Subtract counts for chars in s2
        for (char c : s2.toCharArray()) {
            freq[c]--;
        }

        // If any frequency ≠ 0 → not an anagram
        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input strings
        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        // Check and print result
        if (areAnagrams(str1, str2)) {
            System.out.println(str1 + " and " + str2 + " are Anagrams.");
        } else {
            System.out.println(str1 + " and " + str2 + " are NOT Anagrams.");
        }

        sc.close();
    }
}
