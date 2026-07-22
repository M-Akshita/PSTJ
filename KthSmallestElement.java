import java.util.Arrays;
import java.util.Scanner;

public class KthSmallestElement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read array size
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        // Create array
        int[] arr = new int[n];

        // Read array elements
        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Read the value of K
        System.out.print("Enter the value of K: ");
        int k = sc.nextInt();

        // Sort the array
        Arrays.sort(arr);

        // Check if K is valid
        if (k >= 1 && k <= n) {
            System.out.println("The " + k + "th smallest element is: " + arr[k - 1]);
        } else {
            System.out.println("Invalid value of K.");
        }

        sc.close();
    }
}