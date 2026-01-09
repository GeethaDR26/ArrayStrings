public class HiddenSquare {
    public static void main(String[] args) {
        int x = 1;
         while (true) {
             int square = x * x;
             if (square % 100 == 25) {
                 System.out.println("X:" + x +", "  + x + "^2" + ": "  + square);
                 break;
             }
             x++;
         }
    }
}
