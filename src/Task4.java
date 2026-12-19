import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[7];

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = input.nextInt();
        }

        int limit = input.nextInt();

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > limit) {
                numbers[i] = limit;
            }

            System.out.print(numbers[i] + " ");
        }
    }
}
