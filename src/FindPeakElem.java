import java.util.Scanner;

public class FindPeakElem {
    public static int findPeakElement(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] > nums[mid + 1]) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left; // or right, since left == right
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array");
        int n = sc.nextInt();

        int[] nums = new int[n];
        System.out.println("Enter the elements in the array");
        for(int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        int peakIndex = findPeakElement(nums);
        System.out.println("The peak elemnets index is:");
        System.out.println(peakIndex);
        sc.close();
    }
}
