import java.util.Scanner;

public class Gas_Station {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the value of n: ");
        int n = input.nextInt();
        System.out.println("Enter the values of Gas: ");
        int[] gas = new int[n];
        for(int i=0;i<n;i++){
            gas[i] = input.nextInt();
        }
        System.out.println("Enter the value of Cost: ");
        int[]  cost = new int[n];
        for(int i=0;i<n;i++){
            cost[i] = input.nextInt();
        }
        int result = canCompleteCircuit(gas, cost);
        System.out.println(result);
    }
    public static int canCompleteCircuit(int[] gas, int[] cost){
        int gasIndex = 0;
        int costIndex = 0;
        int tank = 0;
        int start = 0;
        for (int i=0;i<gas.length;i++){
            gasIndex += gas[i];
            costIndex += cost[i];
            tank +=  gas[i] - cost[i];

            if(tank < 0){
                start = i+1;
                tank = 0;
            }
        }
        if(gasIndex < costIndex){
            return -1;
        }
        return start;
    }
}
