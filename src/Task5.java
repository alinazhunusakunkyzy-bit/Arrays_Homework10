import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] prices = new int[5];
        int total = 0;

        for (int i = 0; i < prices.length; i++) {
            prices[i] = input.nextInt();
            total += prices[i];
        }

        double average = (double) total / prices.length;

        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
    }
}
