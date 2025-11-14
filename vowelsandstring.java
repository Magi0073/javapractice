import java.util.*;
public class vowelsandstring {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next().toLowerCase();
        int c=0;
        int v=0;
        Set<Character>vow=new HashSet<>(Arrays.asList('a','e','i','o','u','A','E','I','O','U'));
        for(int i=0;i<s.length();i++){
            if(vow.contains(s.charAt(i))){
                v++;
            }
            else{
                c++;
            }
        }
        System.out.print(c +"  "+v);
    }
}
