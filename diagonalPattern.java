import java.util.*;
public class diagonalPattern {
    public static void main(String[] args){
        int n=7;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){l
                if(i==1 || i==n){
                    System.out.print(j+" ");
                }
                else if ((j == 1 && (i != 1 && i != n)) || (j == n && (i != 1 && i != n))) {
                    System.out.print(j+" ");
                }
                else if((i==j) &&(i!=1 && i!=n) ) System.out.print(j+" ");
                else if(i+j-1==n) System.out.print(j+" ");
                else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

    }
}
