package Bai10;

import java.util.Random;
import java.util.Scanner;

public class Bai10 {

    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int r = random.nextInt(20) + 1;
        int g;
        int count = 0;

        do {
            System.out.print("Guess any number: ");
            g = scanner.nextInt();

            if (g == r) {
                System.out.println("You Win!");
            } else if (g < r) {
                System.out.println("This Number > " + g);
            } else if (g > r) {
                System.out.println("This Number < " + g);
            }

            count++;

        } while (g != r);

        System.out.println("Guess quantity: " + count);
    }
}