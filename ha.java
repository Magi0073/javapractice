import java.util.Scanner;
public class ha {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            int temp=i;
            int sum= n-1;
            for(int j=1;j<=i;j++){
                System.out.print(temp+" ");
                temp+=sum;
                sum--;

            }
            System.out.println();
        }
    }
}

