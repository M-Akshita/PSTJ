import java.util.Scanner;

interface DigitSum {
    int sum(int n);
}

public class SumOfEvenOrOddDigits {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        System.out.print("Enter choice (1-Even Digits, 2-Odd Digits): ");
        int choice = sc.nextInt();

        DigitSum evenSum = (n) -> {
            int sum = 0;
            while (n > 0) {
                int digit = n % 10;
                if (digit % 2 == 0) {
                    sum += digit;
                }
                n /= 10;
            }
            return sum;
        };

        DigitSum oddSum = (n) -> {
            int sum = 0;
            while (n > 0) {
                int digit = n % 10;
                if (digit % 2 != 0) {
                    sum += digit;
                }
                n /= 10;
            }
            return sum;
        };

        if (choice == 1) {
            System.out.println("Sum of even digits = " + evenSum.sum(num));
        } else if (choice == 2) {
            System.out.println("Sum of odd digits = " + oddSum.sum(num));
        } else {
            System.out.println("Invalid choice.");
        }

        sc.close();
    }
}