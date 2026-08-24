package Bai7;

import java.util.Scanner;

public class Bai7 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double n;
        double sum = 0;
        int count = 0;

        do {
            System.out.print("Nhap so: ");
            n = scanner.nextDouble();

            if (n != 0) {
                sum += n;
                count++;
            }

        } while (n != 0);

        if (count == 0) {
            System.out.println("Chua co du lieu");
        } else {
            System.out.println("Sum: " + sum);
            System.out.println("Count: " + count);
            System.out.println("Average: " + sum / count);
        }
    }
}
