 class Zoho6{
     public static void main(String[] args){
         int[] arr={106,12,13,16};
         int A=6;
         int sum=0;
         for(int i=0;i<arr.length;i++){
             if(isdigit(arr[i],A)){
                 sum+=i;
             }
         }
         System.out.print(sum);
     }
     public static boolean isdigit(int val,int a){
         while(val>0){
             int n=val%10;
             if(n==a){
                 return true;
             }
             val=val/10;
         }
         return false   ;
     }
 }
