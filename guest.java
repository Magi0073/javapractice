import java.util.*;
public class guest {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int i=0;
        boolean[] nums=new boolean[n];
        while(!nums[i]){
            nums[i]=true;
            i=(i+k)%n;
        }
        boolean isValid=false;

        for(int j=0;j<n;j++){
            if(!nums[j]){
                System.out.print(j+1+" ");
                isValid=true;
            }
        }
        if(!isValid){
            System.out.print(0);
        }
    }

}
