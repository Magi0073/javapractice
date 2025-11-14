import java.util.*;
public class findElementInfinityArray {
    public static void main(String[] args){
        int[] arr={1,2,3,4,5,6,7,8,9,11,22,33,44,55,67,77,88,99,111,112,113,114,116};
        int target=77;
        System.out.println(ans(arr,target));
    }
    static int ans(int[] arr,int target){
        int start=0;
        int end=1;
        while(target>arr[end]){
            start=end+1;
            end+=(end+1)*2;
        }
        return binarySearch(arr,target,start,end);
    }
    static int binarySearch(int[] arr,int target,int start,int end){
        while(start<=end) {
            int mid = (start + end) / 2;
            if (target > arr[mid]) {
                start = mid + 1;
            } else if (target < arr[mid]) {
                end = mid - 1;
            } else {
                return mid;
            }
        }
        return -1;
    }
}
