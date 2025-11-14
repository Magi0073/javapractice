import java.util.Scanner;
import java.util.regex.*;

public class MinRegex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        String pattern = sc.next();
        System.out.println(FirstMatch(input, pattern));
    }

    public static String FirstMatch(String inp, String patter) {
        Pattern pattern = Pattern.compile(patter);
        Matcher matcher = pattern.matcher(inp);
        if (matcher.find()) {
            return matcher.group();
        }
        return "";
    }
}
