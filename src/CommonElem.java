import java.util.*;

public class CommonElem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows (M): ");
        int m = sc.nextInt();
        System.out.print("Enter number of columns (N): ");
        int n = sc.nextInt();

        int[][] mat = new int[m][n];
        System.out.println("Enter elements of the matrix:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        findCommonElements(mat, m, n);
    }

    static void findCommonElements(int[][] mat, int m, int n) {
        Map<Integer, Integer> map = new HashMap<>();

        // Add first row elements with count 1
        for (int j = 0; j < n; j++) {
            map.put(mat[0][j], 1);
        }

        // For rest of the rows
        for (int i = 1; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // If element is seen in previous rows
                if (map.containsKey(mat[i][j]) && map.get(mat[i][j]) == i) {
                    // Increase count by 1 (only once per row)
                    map.put(mat[i][j], i + 1);
                }
            }
        }

        System.out.print("Common elements in all rows: ");
        boolean found = false;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == m) {
                System.out.print(entry.getKey() + " ");
                found = true;
            }
        }

        if (!found)
            System.out.print("None");
    }
}
