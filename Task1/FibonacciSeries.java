import java.util.Scanner;

public class FibonacciSeries {

    // Method to print Fibonacci series
    public static void generateFibonacci(int terms) {

        int first = 0;
        int second = 1;

        System.out.println("Fibonacci Series:");

        for (int i = 1; i <= terms; i++) {
            System.out.print(first + " ");

            int next = first + second;
            first = second;
            second = next;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of terms: ");

        // Input validation
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input! Please enter a positive whole number.");
            return;
        }

        int terms = sc.nextInt();

        if (terms <= 0) {
            System.out.println("Please enter a number greater than 0.");
        } else {
            generateFibonacci(terms);
        }

        sc.close();
    }
}