import java.util.*;
 class Leader{
     public static void main(String[] args){
         int[] arr={16,17,4,3,5,2};
         List<Integer> list=new ArrayList<>();
         int max=Integer.MIN_VALUE;
         for(int i=arr.length-1;i>=0;i--){
             if(arr[i]>max){
                 list.add(arr[i]);
                 max=arr[i];
             }
         }
         Collections.reverse(list);
         for(int num:list){
             System.out.print(num+" ");
         }
     }
 }

