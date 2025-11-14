import java.util.*;
class Zoho1 {
    public static void main(String[] args) {
        int[] arr = {10,8,1,4,9,2,7,5,6,3,1,3,9,10,4,2};
        int n = arr.length;
        int m1 = 3,m2 = 2,m3 = 1;
        int n1 = 3,n2 = 3,n3 = 3;
        int row = Math.max(n1,Math.max(n2,n3));
        ArrayList<Integer>[] al = new ArrayList[row];
        for(int i=0;i<row;i++){
            al[i] = new ArrayList<>();
        }
        int idx = 0;
        for(int i=0;i<n1;i++){
            for(int j=0;j<m1;j++){
                if(idx<n) al[i].add(arr[idx++]
                );
            }
        }
        for(int i=0;i<n2;i++){
            for(int j=0;j<m2;j++){
                if(idx<n) al[i].add(arr[idx++]);
            }
        }
        for(int i=0;i<n3;i++){
            for(int j=0;j<m3;j++){
                if(idx<n) al[i].add(arr[idx++]);
            }
        }for(List<Integer>op:al) System.out.println(op);
    }

}