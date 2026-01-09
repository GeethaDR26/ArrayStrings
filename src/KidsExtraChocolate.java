import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class KidsExtraChocolate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of children:");
        int n = sc.nextInt();
        int[] chocolate = new int[n];
        System.out.println("Give chocolates to the children: ");
        for (int i = 0; i < n; i++) {
            chocolate[i] = sc.nextInt();
        }
        System.out.println("Give extra chocolates to each kid:");
        int extra =  sc.nextInt();

        System.out.println(kidsChocolate(chocolate, extra));
    }

    public static List<Boolean> kidsChocolate(int[] chocolates, int extra) {
        List<Boolean> result = new ArrayList<>();

        int maxChoco = 0;
        for (int c : chocolates) {
            if (c > maxChoco) {
                maxChoco = c;
            }
        }
        // check each child
        for (int c : chocolates) {
            if (c +  extra >= maxChoco) {
                result.add(true);
            } else {
                result.add(false);
            }
        }
        return result;
    }
}
