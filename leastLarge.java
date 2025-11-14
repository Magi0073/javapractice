import java.util.*;
public class leastLarge{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++) arr[i] = sc.nextInt();
        int[] val = arr.clone();
        Arrays.sort(val);
        Map<Integer,Integer>map = new HashMap<>();
        for(int i=0;i<n;i++) map.put(val[i],i);
        int[] res = new int[n];

        for(int i=0;i<n;i++){
            if(map.get(arr[i])==n-1) res[i] = -1;
            else res[i] = val[map.get(arr[i])+1];

        }
        System.out.println(Arrays.toString(res));
    }
}