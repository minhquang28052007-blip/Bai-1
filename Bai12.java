package Bai12;

import java.util.Random;
import java.util.Scanner;

public class Bai12 {

    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int wrong = 0;
        int score = 0;

        while (wrong < 3) {

            int count = random.nextInt(4) + 2;
            int sum = 0;

            System.out.print("Question: ");

            for (int i = 1; i <= count; i++) {
                int n = random.nextInt(10) + 1;

                sum += n;

                System.out.print(n);

                if (i < count) {
                    System.out.print(" + ");
                }
            }

            System.out.print(" = ");
            int answer = scanner.nextInt();

            if (answer == sum) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong!");
                wrong++;
            }
        }

        System.out.println("Score: " + score);
    }
}