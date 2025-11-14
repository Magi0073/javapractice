import java.util.*;
public class Zoho3 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            List<Integer>li=new ArrayList<>();
            li.add(arr[i]);
            for(int j=i+1;j<n;j++){
                if(arr[j]>=li.get(li.size()-1)){
                    li.add(arr[j]);
                    if(li.size()>=2){
                        for(int num:li) {
                            System.out.print(num + " ");
                        }
                        System.out.println();
                    }
                }
                else{
                    break;
                }
            }
        }
    }
}
