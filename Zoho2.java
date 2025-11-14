import java.util.*;
public class Zoho2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int limit=sc.nextInt();
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        int i=0,j=n-1;
        int boat=0;
        while(i<=j){
            if(arr[i]+arr[j]==limit){
                i++;
            }
            j--;
            boat++;
        }
        System.out.println(boat);

    }
}
