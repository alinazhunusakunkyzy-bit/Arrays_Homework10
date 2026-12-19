import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[8];
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = input.nextInt();
        }

        for (int i = 1; i < numbers.length; i += 2) {
            sum += numbers[i];
        }

        System.out.println("Sum: " + sum);
    }
}
