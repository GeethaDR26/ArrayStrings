import java.util.Scanner;

public class First_occurance_haystack {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String hayStack = input.nextLine();
        System.out.println("Enter the String: ");
        String needleStack = input.nextLine();

        Solution sol = new Solution();
        int res = sol.firstOccuranceHaystack(hayStack, needleStack);
        System.out.println("The first occurance of the haystack is: " + res);
    }

    public static class Solution {
        public int firstOccuranceHaystack(String haystack,  String needle) {
            int haystackLength = haystack.length();
            int needleLength = needle.length();
            if (haystackLength < needleLength) return -1;

            for (int i = 0; i < haystackLength - needleLength; i++) {
                if (haystack.substring(i, i + needleLength).equals(needle)) {
                    return i;
                }
            }
            return -1;
        }
    }
}
