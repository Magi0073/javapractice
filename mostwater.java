import java.util.*;
class mostwater {
    public static void main(String [] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] height=new int[n];
        for(int i=0;i<height.length;i++){
            height[i]=sc.nextInt();
        }
        int max = 0;
        for (int i = 0; i < height.length; i++) {
            for (int j = i + 1; j < height.length; j++) {
                int h = Math.min(height[i], height[j]);
                int b = j - i;
                int area = h * b;
                if (area > max) {
                    max = area;
                }
            }
        }
        System.out.println(max);
    }
}
