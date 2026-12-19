import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[6];
        int[] doubled = new int[6];

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = input.nextInt();
            doubled[i] = numbers[i] * 2;
        }

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        System.out.println();

        for (int i = 0; i < doubled.length; i++) {
            System.out.print(doubled[i] + " ");
        }
    }
}
