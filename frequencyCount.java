import java.util.HashMap;
import java.util.Scanner;

public class frequencyCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        HashMap<Character,Integer>hp=new HashMap<>();
        for(char c: str.toCharArray()){
            if(c!=' ') {
                hp.put(c, hp.getOrDefault(c, 0) + 1);
            }

        }

        for(char ch: hp.keySet()){
            System.out.println(ch+"->"+hp.get(ch));
        }
        sc.close();
    }
}
