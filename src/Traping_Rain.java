import java.util.Scanner;

public class Traping_Rain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array : ");
        int n = sc.nextInt();
        System.out.print("Enter the height of the buildings : ");
        int[] height =  new int[n];
        for(int i=0;i<n;i++){
            height[i] = sc.nextInt();
        }
        int result = trap(height);
        System.out.println(result);
    }
    public static int trap(int[] arr){
        int n = arr.length;
        int left = 0;
        int right = n-1;
        int leftMax = 0;
        int rightMax = 0;
        int water = 0;
        while(left<right){
            if(arr[left] < arr[right]){
                if (arr[left] >= leftMax){
                    leftMax = arr[left];

                } else {
                    water += leftMax - arr[left];
                }
                left++;
            } else {
                if (arr[right] >= rightMax){
                    rightMax = arr[right];

                } else {
                    water += rightMax - arr[right];
                }
                right--;
            }
        }
        return water;
    }
}