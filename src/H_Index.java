import java.util.Arrays;
import java.util.Scanner;

public class H_Index {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of n");
        int n=sc.nextInt();
        System.out.println("Enter the array values:");
        int[] cite = new int[n];
        for (int i=0;i<n;i++){
            cite[i]=sc.nextInt();
        }
        int result = hIndex(cite);
        System.out.println(result);
    }

    public static int hIndex(int[] cite) {
        Arrays.sort(cite);
        int n = cite.length;
        for (int i = 0; i < n; i++) {
            int h = n - i;
            if (cite[i] > h) {
                return h;
            }
        }
        return 0;
    }
}
