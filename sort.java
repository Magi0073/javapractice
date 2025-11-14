import java.util.*;
public class sort {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        ArrayList<Integer>odd=new ArrayList<>();
        ArrayList<Integer>even=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                even.add(arr[i]);
            }
            else{
                odd.add(arr[i]);
            }
        }
        Collections.sort(even);
        Collections.sort(odd);
        List<Integer>ans=new ArrayList<>();
        int j=0;
        int k=odd.size()-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                ans.add(even.get(j++));

            }
            else{
                ans.add(odd.get(k--));

            }
        }
        System.out.println(ans);
    }
}
