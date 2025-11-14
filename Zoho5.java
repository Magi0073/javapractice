import java.util.*;
class Main{
     public static void main(String[] args){
         int[] arr={0,5,6,0,9,0,0,1};
         int max=Integer.MIN_VALUE;
         for(int i=0;i<arr.length-2;i++){
             if(max<arr[i]+arr[i+1]){
                 max=arr[i]+arr[i+1];
             }
         }
         System.out.print(max);
     }
 }
