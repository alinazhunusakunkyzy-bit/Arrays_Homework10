import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] scores = new int[6];
        int count = 0;

        for (int i = 0; i < scores.length; i++) {
            scores[i] = input.nextInt();

            if (scores[i] >= 60) {
                count++;
            }
        }

        System.out.println("Passed: " + count);
    }
}
